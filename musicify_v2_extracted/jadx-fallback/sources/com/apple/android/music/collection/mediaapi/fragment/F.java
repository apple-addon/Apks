package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public interface F {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final com.apple.android.music.collection.mediaapi.fragment.F.a f38723s = null;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.F.a f38724a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final java.lang.String f38725b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final java.lang.String f38726c = null;

        static {
                com.apple.android.music.collection.mediaapi.fragment.F$a r0 = new com.apple.android.music.collection.mediaapi.fragment.F$a
                r0.<init>()
                com.apple.android.music.collection.mediaapi.fragment.F.a.f38724a = r0
                kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
                java.lang.Class<com.apple.android.music.collection.mediaapi.fragment.F> r1 = com.apple.android.music.collection.mediaapi.fragment.F.class
                vi.d r2 = r0.b(r1)
                java.lang.String r2 = r2.h()
                java.lang.String r3 = ".display_text"
                java.lang.String r2 = A.c.d(r2, r3)
                com.apple.android.music.collection.mediaapi.fragment.F.a.f38725b = r2
                vi.d r0 = r0.b(r1)
                java.lang.String r0 = r0.h()
                java.lang.String r1 = ".display_title"
                java.lang.String r0 = A.c.d(r0, r1)
                com.apple.android.music.collection.mediaapi.fragment.F.a.f38726c = r0
                return
        }
    }

    static {
            com.apple.android.music.collection.mediaapi.fragment.F$a r0 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38724a
            com.apple.android.music.collection.mediaapi.fragment.F.f38723s = r0
            return
    }

    default boolean a0(com.apple.android.music.collection.mediaapi.fragment.F r2) {
            r1 = this;
            android.content.Context r1 = r1.requireContext()
            android.content.res.Resources r1 = r1.getResources()
            r0 = 2131034133(0x7f050015, float:1.7678775E38)
            boolean r1 = r1.getBoolean(r0)
            if (r1 == 0) goto L14
            boolean r1 = r2 instanceof com.apple.android.music.collection.mediaapi.fragment.E
            return r1
        L14:
            boolean r1 = r2 instanceof com.apple.android.music.collection.mediaapi.fragment.CollectionNotesBottomSheetFragment
            return r1
    }

    void dismiss();

    default boolean e(com.apple.android.music.collection.mediaapi.fragment.F r5, androidx.fragment.app.G r6) {
            r4 = this;
            boolean r5 = r4.a0(r5)
            if (r5 != 0) goto L38
            r4.dismiss()
            o7.E r6 = new o7.E
            android.content.Context r0 = r4.requireContext()
            r6.<init>(r0)
            android.os.Bundle r0 = r4.getArguments()
            r1 = 0
            com.apple.android.music.collection.mediaapi.fragment.F$a r2 = com.apple.android.music.collection.mediaapi.fragment.F.f38723s
            if (r0 == 0) goto L25
            r2.getClass()
            java.lang.String r3 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38726c
            java.lang.String r0 = r0.getString(r3)
            goto L26
        L25:
            r0 = r1
        L26:
            android.os.Bundle r4 = r4.getArguments()
            if (r4 == 0) goto L35
            r2.getClass()
            java.lang.String r1 = com.apple.android.music.collection.mediaapi.fragment.F.a.f38725b
            java.lang.String r1 = r4.getString(r1)
        L35:
            r6.N0(r0, r1)
        L38:
            return r5
    }

    android.os.Bundle getArguments();

    android.content.Context requireContext();
}
