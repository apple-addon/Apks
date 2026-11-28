package com.apple.android.music.collection.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class DialogHostFragmentKt {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    public static final void a(android.os.Bundle r1, java.lang.Class<?> r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = com.apple.android.music.collection.fragment.DialogHostFragment.f38410d
            r1.putSerializable(r0, r2)
            java.lang.String r2 = com.apple.android.music.collection.fragment.DialogHostFragment.f38411e
            r0 = 2132082716(0x7f15001c, float:1.9805554E38)
            r1.putInt(r2, r0)
            java.lang.String r2 = com.apple.android.music.collection.fragment.DialogHostFragment.f38412f
            r0 = 2131165466(0x7f07011a, float:1.794515E38)
            r1.putInt(r2, r0)
            java.lang.String r2 = com.apple.android.music.collection.fragment.DialogHostFragment.f38413g
            r0 = 2131165465(0x7f070119, float:1.7945148E38)
            r1.putInt(r2, r0)
            return
    }

    public static final void b(android.os.Bundle r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "intent_key_is_dialog_flow"
            r1 = 1
            r2.putBoolean(r0, r1)
            java.lang.String r0 = "intent_key_is_dialog_flow_origin"
            r2.putBoolean(r0, r1)
            return
    }

    public static final boolean c(android.os.Bundle r1) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "intent_key_is_dialog_flow"
            boolean r1 = r1.getBoolean(r0)
            return r1
    }

    public static final boolean d(android.view.View r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r2, r0)
            r0 = 0
            androidx.fragment.app.o r2 = com.apple.android.music.library3.librarypin.p.g(r2)     // Catch: java.lang.IllegalStateException -> L1b
            com.apple.android.music.common.BaseActivityFragment r2 = (com.apple.android.music.common.BaseActivityFragment) r2     // Catch: java.lang.IllegalStateException -> L1b
            android.os.Bundle r2 = r2.getArguments()     // Catch: java.lang.IllegalStateException -> L1b
            if (r2 == 0) goto L1a
            boolean r2 = c(r2)     // Catch: java.lang.IllegalStateException -> L1b
            r1 = 1
            if (r2 != r1) goto L1a
            return r1
        L1a:
            return r0
        L1b:
            java.lang.Class<com.apple.android.music.collection.fragment.DialogHostFragmentKt$a> r2 = com.apple.android.music.collection.fragment.DialogHostFragmentKt.a.class
            java.lang.reflect.Method r2 = r2.getEnclosingMethod()
            if (r2 == 0) goto L26
            r2.getName()
        L26:
            return r0
    }

    public static final void e(android.view.View r1, android.os.Bundle r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            androidx.fragment.app.o r1 = com.apple.android.music.library3.librarypin.p.g(r1)     // Catch: java.lang.IllegalStateException -> Lc
            f(r1, r2)     // Catch: java.lang.IllegalStateException -> Lc
        Lc:
            return
    }

    public static final void f(androidx.fragment.app.ComponentCallbacksC2867o r1, android.os.Bundle r2) {
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.l.g(r1, r0)
            android.os.Bundle r1 = r1.getArguments()
            java.lang.String r0 = "intent_key_is_dialog_flow"
            if (r1 == 0) goto L12
            boolean r1 = r1.getBoolean(r0)
            goto L13
        L12:
            r1 = 0
        L13:
            r2.putBoolean(r0, r1)
            return
    }
}
