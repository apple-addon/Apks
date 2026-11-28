package com.apple.android.music.settings.view;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@java.lang.Deprecated
public class DownloadLocationListPreference extends androidx.preference.ListPreference {
    public DownloadLocationListPreference(android.content.Context r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    public DownloadLocationListPreference(android.content.Context r1, android.util.AttributeSet r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public final void w() {
            r4 = this;
            com.apple.android.music.settings.services.MediaTransferService$b r0 = com.apple.android.music.settings.services.MediaTransferService.f49220f
            com.apple.android.music.settings.services.MediaTransferService$b r1 = com.apple.android.music.settings.services.MediaTransferService.b.ONGOING
            if (r0 != r1) goto L7
            goto L41
        L7:
            boolean r0 = com.apple.android.music.download.controller.a.l()
            if (r0 == 0) goto L42
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 1
            r0.<init>(r1)
            com.apple.android.music.commerce.fragments.b$d r1 = new com.apple.android.music.commerce.fragments.b$d
            android.content.Context r4 = r4.f32921a
            r2 = 2132019111(0x7f1407a7, float:1.9676548E38)
            java.lang.String r2 = r4.getString(r2)
            Pa.a r3 = new Pa.a
            r3.<init>()
            r1.<init>(r2, r3)
            r0.add(r1)
            boolean r1 = r4 instanceof com.apple.android.music.common.activity.BaseActivity
            if (r1 == 0) goto L41
            r1 = r4
            com.apple.android.music.common.activity.BaseActivity r1 = (com.apple.android.music.common.activity.BaseActivity) r1
            r2 = 2132020055(0x7f140b57, float:1.9678462E38)
            java.lang.String r2 = r4.getString(r2)
            r3 = 2132020054(0x7f140b56, float:1.967846E38)
            java.lang.String r4 = r4.getString(r3)
            r1.n0(r2, r0, r4)
        L41:
            return
        L42:
            super.w()
            return
    }
}
