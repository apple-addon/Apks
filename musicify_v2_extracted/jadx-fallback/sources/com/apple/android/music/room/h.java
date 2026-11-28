package com.apple.android.music.room;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.LinkedHashSet f48633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p054c8.b f48634b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.apple.android.music.room.h.a f48635c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements android.view.View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.room.h f48636a;

        public a(com.apple.android.music.room.h r1) {
                r0 = this;
                r0.<init>()
                r0.f48636a = r1
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto L13
                com.apple.android.music.room.h r1 = r1.f48636a
                r1.getClass()
                java.util.LinkedHashSet r1 = r1.f48633a
                r1.add(r2)
            L13:
                return
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(android.view.View r2) {
                r1 = this;
                java.lang.String r0 = "v"
                kotlin.jvm.internal.l.g(r2, r0)
                boolean r0 = r2 instanceof androidx.recyclerview.widget.RecyclerView
                if (r0 == 0) goto L13
                com.apple.android.music.room.h r1 = r1.f48636a
                r1.getClass()
                java.util.LinkedHashSet r1 = r1.f48633a
                r1.remove(r2)
            L13:
                return
        }
    }

    public h() {
            r2 = this;
            r2.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r2.f48633a = r0
            c8.c r0 = new c8.c
            r0.<init>()
            c8.b r1 = new c8.b
            r1.<init>(r0)
            r2.f48634b = r1
            com.apple.android.music.room.h$a r0 = new com.apple.android.music.room.h$a
            r0.<init>(r2)
            r2.f48635c = r0
            return
    }

    public static void a(com.apple.android.music.mediaapi.models.EditorialElement r8, int r9) {
            java.lang.String r0 = "element"
            kotlin.jvm.internal.l.g(r8, r0)
            r5 = 0
            r6 = 0
            r2 = 0
            java.lang.String r4 = "shelf"
            r7 = 112(0x70, float:1.57E-43)
            r1 = r8
            r3 = r9
            com.apple.android.music.metrics.c.c(r1, r2, r3, r4, r5, r6, r7)
            return
    }
}
