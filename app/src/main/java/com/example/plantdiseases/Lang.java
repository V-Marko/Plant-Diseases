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

    public static final int WELCOME = 29;
    public static final int BANNER = 30;
    public static final int FARMS_COUNT = 31;
    public static final int GREENHOUSES = 32;
    public static final int QUICK = 33;
    public static final int DIAGNOSTICS = 34;
    public static final int REMINDERS = 35;
    public static final int NO_REMINDERS = 36;
    public static final int NAV_HOME = 37;
    public static final int NAV_FARMS = 38;
    public static final int NAV_DIAG = 39;
    public static final int NAV_JOURNAL = 40;
    public static final int NAV_PROFILE = 41;
    public static final int SOON = 42;

    public static final int SETTINGS = 43;
    public static final int LANGUAGE = 44;
    public static final int EDIT_NAME = 45;
    public static final int CHANGE_PASSWORD = 46;
    public static final int RESET_SENT = 47;
    public static final int NAME_SAVED = 48;
    public static final int ACCOUNT = 49;
    public static final int LOGOUT_CONFIRM = 50;
    public static final int OLD_PASSWORD = 51;
    public static final int NEW_PASSWORD = 52;
    public static final int PASSWORD_CHANGED = 53;

    public static final int NOTIFICATIONS = 54;
    public static final int NOTIF_WATERING = 55;
    public static final int NOTIF_WATERING_SUB = 56;
    public static final int NOTIF_DISEASE = 57;
    public static final int NOTIF_DISEASE_SUB = 58;
    public static final int NOTIF_DENIED = 59;
    public static final int ABOUT = 60;
    public static final int VERSION = 61;
    public static final int ABOUT_TEXT = 62;
    public static final int CLOSE = 63;

    // Порядок языков: ru, hy, en
    private static final String[][] TEXTS = {
            /* 0 */ {
            "Управляйте своим хозяйством. Следите за состоянием растений. Сохраняйте историю выращивания.",
            "Կառավարեք ձեր տնտեսությունները։ Հետևեք բույսերին։ Պահպանեք մշակության պատմությունը։",
            "Manage your farm. Monitor the condition of your plants. Keep a record of your cultivation history."},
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
            /* 28 */ {"Здравствуйте", "Բարև", "Hello"},
            /* 29 */ {"Добро пожаловать!", "Բարի գալուստ։", "Welcome!"},
            /* 30 */ {"Ваши хозяйства и растения под контролем.",
            "Ձեր տնտեսություններն ու բույսերը վերահսկողության տակ են։",
            "Your farms and plants are under control."},
            /* 31 */ {"Хозяйства", "Տնտեսություններ", "Farms"},
            /* 32 */ {"Теплиц", "Ջերմոցներ", "Greenhouses"},
            /* 33 */ {"Быстрые действия", "Արագ գործողություններ", "Quick actions"},
            /* 34 */ {"Диагностика", "Ախտորոշում", "Diagnostics"},
            /* 35 */ {"Ближайшие напоминания", "Մոտակա հիշեցումներ", "Upcoming reminders"},
            /* 36 */ {"Пока нет напоминаний. Они появятся, когда вы настроите расписание полива.",
            "Հիշեցումներ դեռ չկան։ Դրանք կհայտնվեն, երբ կարգավորեք ջրելու ժամանակացույցը։",
            "No reminders yet. They will appear once you set up a watering schedule."},
            /* 37 */ {"Главная", "Գլխավոր", "Home"},
            /* 38 */ {"Хозяйства", "Տնտեսություններ", "Farms"},
            /* 39 */ {"Диагностика", "Ախտորոշում", "Diagnostics"},
            /* 40 */ {"Журнал", "Օրագիր", "Journal"},
            /* 41 */ {"Профиль", "Պրոֆիլ", "Profile"},
            /* 42 */ {"Скоро будет доступно", "Շուտով հասանելի կլինի", "Coming soon"},
            /* 43 */ {"Настройки", "Կարգավորումներ", "Settings"},
            /* 44 */ {"Язык приложения", "Հավելվածի լեզուն", "App language"},
            /* 45 */ {"Изменить имя", "Փոխել անունը", "Change name"},
            /* 46 */ {"Сменить пароль", "Փոխել գաղտնաբառը", "Change password"},
            /* 47 */ {"Письмо для смены пароля отправлено на вашу почту",
            "Գաղտնաբառը փոխելու նամակը ուղարկվել է ձեր էլ. փոստին",
            "A password reset email has been sent to your address"},
            /* 48 */ {"Имя сохранено", "Անունը պահպանված է", "Name saved"},
            /* 49 */ {"Аккаунт", "Հաշիվ", "Account"},
            /* 50 */ {"Выйти из аккаунта?", "Դուրս գա՞լ հաշվից", "Log out of your account?"},
            /* 51 */ {"Текущий пароль", "Ընթացիկ գաղտնաբառ", "Current password"},
            /* 52 */ {"Новый пароль", "Նոր գաղտնաբառ", "New password"},
            /* 53 */ {"Пароль изменён", "Գաղտնաբառը փոխվել է", "Password changed"},
            /* 54 */ {"Уведомления", "Ծանուցումներ", "Notifications"},
            /* 55 */ {"Напоминания о поливе", "Ջրելու հիշեցումներ", "Watering reminders"},
            /* 56 */ {"По расписанию полива ваших теплиц",
            "Ըստ ձեր ջերմոցների ջրելու ժամանակացույցի",
            "Based on your greenhouse watering schedule"},
            /* 57 */ {"Предупреждения о болезнях", "Զգուշացումներ հիվանդությունների մասին", "Disease alerts"},
            /* 58 */ {"Новые случаи болезней в вашем регионе",
            "Հիվանդությունների նոր դեպքեր ձեր տարածաշրջանում",
            "New disease cases in your region"},
            /* 59 */ {"Разрешите уведомления в настройках телефона",
            "Թույլատրեք ծանուցումները հեռախոսի կարգավորումներում",
            "Please allow notifications in your phone settings"},
            /* 60 */ {"О приложении", "Հավելվածի մասին", "About the app"},
            /* 61 */ {"Версия", "Տարբերակ", "Version"},
            /* 62 */ {"PlantDiseases помогает фермерам, выращивающим помидоры и перец: управлять хозяйствами и теплицами, вести журнал, получать напоминания о поливе и вовремя находить болезни растений.",
            "PlantDiseases-ը օգնում է լոլիկ և պղպեղ աճեցնող ֆերմերներին՝ կառավարել տնտեսություններն ու ջերմոցները, վարել օրագիր, ստանալ ջրելու հիշեցումներ և ժամանակին հայտնաբերել բույսերի հիվանդությունները։",
            "PlantDiseases helps tomato and pepper farmers manage farms and greenhouses, keep a journal, get watering reminders and spot plant diseases early."},
            /* 63 */ {"Закрыть", "Փակել", "Close"}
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