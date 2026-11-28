package com.apple.android.music.library.fragments;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class M implements p308oi.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f43948a;

    public /* synthetic */ M(int r1) {
            r0 = this;
            r0.f43948a = r1
            r0.<init>()
            return
    }

    @Override // p308oi.p
    public final java.lang.Object invoke(java.lang.Object r2, java.lang.Object r3) {
            r1 = this;
            int r1 = r1.f43948a
            java.lang.Integer r2 = (java.lang.Integer) r2
            switch(r1) {
                case 0: goto L18;
                default: goto L7;
            }
        L7:
            r2.intValue()
            Sa.Q r3 = (Sa.Q) r3
            java.lang.String r1 = "option"
            kotlin.jvm.internal.l.g(r3, r1)
            java.io.Serializable r1 = r3.f19232a
            java.lang.String r1 = r1.toString()
            return r1
        L18:
            r2.getClass()
            com.apple.android.music.mediaapi.models.MediaEntity r3 = (com.apple.android.music.mediaapi.models.MediaEntity) r3
            int r1 = com.apple.android.music.library.fragments.LibraryPinsFragment.f43875Q
            java.lang.String r1 = "entity"
            kotlin.jvm.internal.l.g(r3, r1)
            int r1 = r3.getContentType()
            java.lang.Long r2 = r3.getPersistentId()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r0 = "library-pin_item-key-type:"
            r3.<init>(r0)
            r3.append(r1)
            java.lang.String r1 = "-pid:"
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
            return r1
    }
}
