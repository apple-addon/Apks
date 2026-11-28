package h9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends h9.c {
    @Override // com.apple.android.music.common.r
    public final M9.s.a F(int r8, android.view.View r9, com.apple.android.music.common.activity.BaseActivity r10, com.apple.android.music.model.CollectionItemView r11) {
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r9, r0)
            r5 = 0
            r1 = r7
            r3 = r8
            r6 = r9
            r2 = r10
            r4 = r11
            M9.s$a r7 = r1.G(r2, r3, r4, r5, r6)
            M9.s$a r8 = new M9.s$a
            android.os.Bundle r7 = r7.f12367a
            java.lang.String r9 = "getFragmentBundle(...)"
            kotlin.jvm.internal.l.f(r7, r9)
            java.lang.String r9 = "intent_destination_id"
            r10 = 2131363528(0x7f0a06c8, float:1.8346867E38)
            r7.putInt(r9, r10)
            java.lang.String r9 = r4.getTitle()
            java.lang.String r10 = "intent_key_library_detail_title"
            r7.putString(r10, r9)
            java.lang.String r9 = r4.getImageUrl()
            if (r9 != 0) goto L3d
            java.lang.String r9 = r4.getArtworkToken()
        L3d:
            java.lang.String r10 = "artwork_url"
            r7.putString(r10, r9)
            java.lang.String r9 = "intent_key_show_albums_for_type"
            r10 = 6
            r7.putInt(r9, r10)
            java.lang.String r9 = "intent_key_show_albums"
            r10 = 1
            r7.putBoolean(r9, r10)
            r8.<init>(r7)
            return r8
    }
}
