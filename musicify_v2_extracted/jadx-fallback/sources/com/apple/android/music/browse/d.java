package com.apple.android.music.browse;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class d extends p338q8.W2 {

    /* JADX INFO: compiled from: MusicApp */
    public class a extends com.apple.android.music.common.r {
        @Override // com.apple.android.music.common.r, com.apple.android.music.common.R0
        public final void x(android.view.View r8, com.apple.android.music.model.CollectionItemView r9) {
                r7 = this;
                java.lang.String r0 = r9.getRoomUrl()
                java.lang.String r1 = "135"
                java.lang.String r2 = r9.getId()
                boolean r1 = r1.equals(r2)
                if (r1 == 0) goto L2a
                if (r0 == 0) goto L2a
                android.net.Uri r0 = android.net.Uri.parse(r0)
                android.net.Uri$Builder r0 = r0.buildUpon()
                java.lang.String r1 = "with"
                java.lang.String r2 = "cityCharts"
                android.net.Uri$Builder r0 = r0.appendQueryParameter(r1, r2)
                android.net.Uri r0 = r0.build()
                java.lang.String r0 = r0.toString()
            L2a:
                r5 = r0
                com.apple.android.music.common.activity.BaseActivity r2 = r7.K()
                r3 = 2131361948(0x7f0a009c, float:1.8343663E38)
                r1 = r7
                r6 = r8
                r4 = r9
                M9.s$a r7 = r1.G(r2, r3, r4, r5, r6)
                boolean r8 = r4 instanceof com.apple.android.music.model.PageModule
                android.os.Bundle r2 = r7.f12367a
                if (r8 == 0) goto L4b
                r9 = r4
                com.apple.android.music.model.PageModule r9 = (com.apple.android.music.model.PageModule) r9
                java.lang.String r7 = r9.getSectionName()
                java.lang.String r8 = "sectionName"
                r2.putString(r8, r7)
            L4b:
                O4.w r0 = Hj.d.b(r6)
                r4 = 0
                r5 = 12
                r1 = 2131361948(0x7f0a009c, float:1.8343663E38)
                r3 = 0
                M9.p.p(r0, r1, r2, r3, r4, r5)
                return
        }
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final com.apple.android.music.common.R0 f(android.content.Context r2, Z6.f r3) {
            r1 = this;
            com.apple.android.music.browse.d$a r1 = new com.apple.android.music.browse.d$a
            r0 = 0
            r1.<init>(r2, r0)
            r1.f41694a = r3
            return r1
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final int g() {
            r0 = this;
            r0 = 50
            return r0
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final void j(com.apple.android.music.common.views.CustomTextView r4, int r5) {
            r3 = this;
            r3 = 0
            if (r5 <= 0) goto L5
            r0 = r3
            goto L7
        L5:
            r0 = 8
        L7:
            r4.setVisibility(r0)
            if (r5 <= 0) goto L1f
            java.util.Locale r0 = java.util.Locale.getDefault()
            java.text.NumberFormat r0 = java.text.NumberFormat.getInstance(r0)
            r0.setGroupingUsed(r3)
            long r1 = (long) r5
            java.lang.String r3 = r0.format(r1)
            r4.setText(r3)
        L1f:
            return
    }

    @Override // p338q8.W2, p338q8.InterfaceC6171w0
    public final boolean w(com.apple.android.music.model.PageModule r1) {
            r0 = this;
            r0 = 1
            return r0
    }
}
