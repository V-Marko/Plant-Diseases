package com.example.plantdiseases;

import android.content.Context;
import android.content.SharedPreferences;

public class Lang {

    private static final String PREFS = "settings";
    private static final String KEY = "lang";

    public static final int SUBTITLE = 0;
    public static final int LOGIN = 1;
    public static final int REGISTER = 2;
    public static final int LOGIN_HINT = 3;
    public static final int EMAIL = 4;
    public static final int PASSWORD = 5;
    public static final int NO_ACCOUNT = 6;
    public static final int REG_HINT = 7;
    public static final int FULL_NAME = 8;
    public static final int CONFIRM_PASSWORD = 9;
    public static final int HAVE_ACCOUNT = 10;
    public static final int ERR_EMPTY = 11;
    public static final int ERR_EMAIL = 12;
    public static final int ERR_PASS_SHORT = 13;
    public static final int ERR_PASS_MATCH = 14;
    public static final int ERR_EMAIL_EXISTS = 15;
    public static final int ERR_WRONG = 16;
    public static final int REG_OK = 17;
    public static final int ERR_NETWORK = 18;
    public static final int ERR_GENERIC = 19;
    public static final int MY_FARMS = 20;
    public static final int ADD_FARM = 21;
    public static final int FARM_NAME = 22;
    public static final int FARM_LOCATION = 23;
    public static final int SAVE = 24;
    public static final int CANCEL = 25;
    public static final int NO_FARMS = 26;
    public static final int LOGOUT = 27;
    public static final int HELLO = 28;

    // Порядок языков: ru, hy, en
    private static final String[][] TEXTS = {
            /* 0 */ {
            "Управляйте теплицами. Следите за состоянием растений. Сохраняйте историю хозяйства.",
            "Կառավարեք ջերմոցները։ Հետևեք բույսերի վիճակին։ Պահպանեք տնտեսության պատմությունը։",
            "Manage your greenhouses. Monitor plant health. Keep your farm history."},
            /* 1 */ {"Войти", "Մուտք", "Log in"},
            /* 2 */ {"Создать аккаунт", "Ստեղծել հաշիվ", "Create account"},
            /* 3 */ {"С возвращением! Войдите в свой аккаунт",
            "Բարի վերադարձ։ Մուտք գործեք ձեր հաշիվ",
            "Welcome back! Log in to your account"},
            /* 4 */ {"Электронная почта", "Էլ. փոստ", "Email"},
            /* 5 */ {"Пароль", "Գաղտնաբառ", "Password"},
            /* 6 */ {"Нет аккаунта? Создать", "Չունե՞ք հաշիվ։ Ստեղծել", "No account? Create one"},
            /* 7 */ {"Заполните данные, чтобы начать",
            "Լրացրեք տվյալները՝ սկսելու համար",
            "Fill in your details to get started"},
            /* 8 */ {"Имя и фамилия", "Անուն Ազգանուն", "Full name"},
            /* 9 */ {"Повторите пароль", "Կրկնեք գաղտնաբառը", "Confirm password"},
            /* 10 */ {"Уже есть аккаунт? Войти", "Արդեն ունե՞ք հաշիվ։ Մուտք", "Already have an account? Log in"},
            /* 11 */ {"Заполните поле", "Լրացրեք դաշտը", "This field is required"},
            /* 12 */ {"Неверный адрес почты", "Սխալ էլ. փոստ", "Invalid email address"},
            /* 13 */ {"Минимум 6 символов", "Նվազագույնը 6 նիշ", "At least 6 characters"},
            /* 14 */ {"Пароли не совпадают", "Գաղտնաբառերը չեն համընկնում", "Passwords do not match"},
            /* 15 */ {"Аккаунт с такой почтой уже есть",
            "Այս էլ. փոստով հաշիվ արդեն կա",
            "An account with this email already exists"},
            /* 16 */ {"Неверная почта или пароль",
            "Սխալ էլ. փոստ կամ գաղտնաբառ",
            "Wrong email or password"},
            /* 17 */ {"Аккаунт создан", "Հաշիվը ստեղծված է", "Account created"},
            /* 18 */ {"Нет подключения к интернету",
            "Ինտերնետ կապ չկա",
            "No internet connection"},
            /* 19 */ {"Что-то пошло не так. Попробуйте ещё раз",
            "Ինչ-որ բան սխալ ընթացավ։ Փորձեք կրկին",
            "Something went wrong. Please try again"},
            /* 20 */ {"Мои хозяйства", "Իմ տնտեսությունները", "My farms"},
            /* 21 */ {"Добавить хозяйство", "Ավելացնել տնտեսություն", "Add farm"},
            /* 22 */ {"Название хозяйства", "Տնտեսության անվանումը", "Farm name"},
            /* 23 */ {"Местоположение (например, Абовян)",
            "Գտնվելու վայրը (օր.՝ Աբովյան)",
            "Location (e.g. Abovyan)"},
            /* 24 */ {"Сохранить", "Պահպանել", "Save"},
            /* 25 */ {"Отмена", "Չեղարկել", "Cancel"},
            /* 26 */ {"У вас пока нет хозяйств.\nНажмите «+», чтобы добавить.",
            "Դուք դեռ տնտեսություններ չունեք։\nԱվելացնելու համար սեղմեք «+»։",
            "You have no farms yet.\nTap “+” to add one."},
            /* 27 */ {"Выйти", "Դուրս գալ", "Log out"},
            /* 28 */ {"Здравствуйте", "Բարև", "Hello"}
    };

    public static String get(Context c, int key) {
        return TEXTS[key][index(getLang(c))];
    }

    public static String getLang(Context c) {
        SharedPreferences sp = c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        return sp.getString(KEY, "ru");
    }

    public static void setLang(Context c, String code) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
                .edit().putString(KEY, code).apply();
    }

    private static int index(String code) {
        switch (code) {
            case "hy": return 1;
            case "en": return 2;
            default:   return 0;
        }
    }
}