package Ja;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class b extends android.widget.ArrayAdapter<K7.a> {

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.common.views.CustomTextView f9298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.common.views.CustomTextView f9299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.apple.android.music.common.views.CustomTextView f9300c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public androidx.appcompat.widget.AppCompatRadioButton f9301d;

        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final android.view.View getView(int r4, android.view.View r5, android.view.ViewGroup r6) {
            r3 = this;
            java.lang.Object r4 = r3.getItem(r4)
            K7.a r4 = (K7.a) r4
            r6 = 0
            if (r5 != 0) goto L56
            android.content.Context r5 = r3.getContext()
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            r0 = 2131559376(0x7f0d03d0, float:1.8744094E38)
            r1 = 0
            android.view.View r5 = r5.inflate(r0, r1)
            Ja.b$a r0 = new Ja.b$a
            r0.<init>()
            r2 = 2131364567(0x7f0a0ad7, float:1.8348975E38)
            android.view.View r2 = r5.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f9298a = r2
            r2 = 2131362537(0x7f0a02e9, float:1.8344857E38)
            android.view.View r2 = r5.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f9299b = r2
            r2 = 2131364057(0x7f0a08d9, float:1.834794E38)
            android.view.View r2 = r5.findViewById(r2)
            com.apple.android.music.common.views.CustomTextView r2 = (com.apple.android.music.common.views.CustomTextView) r2
            r0.f9300c = r2
            r2 = 2131362291(0x7f0a01f3, float:1.8344358E38)
            android.view.View r2 = r5.findViewById(r2)
            androidx.appcompat.widget.AppCompatRadioButton r2 = (androidx.appcompat.widget.AppCompatRadioButton) r2
            r0.f9301d = r2
            r2.setOnCheckedChangeListener(r1)
            androidx.appcompat.widget.AppCompatRadioButton r1 = r0.f9301d
            r1.setClickable(r6)
            r5.setTag(r0)
            goto L5c
        L56:
            java.lang.Object r0 = r5.getTag()
            Ja.b$a r0 = (Ja.b.a) r0
        L5c:
            com.apple.android.music.common.views.CustomTextView r1 = r0.f9298a
            java.lang.String r2 = r4.f10695a
            r1.setText(r2)
            java.lang.String r1 = r4.f10696b
            if (r1 == 0) goto L9f
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L6e
            goto L9f
        L6e:
            com.apple.android.music.common.views.CustomTextView r1 = r0.f9299b
            r1.setVisibility(r6)
            com.apple.android.music.common.views.CustomTextView r1 = r0.f9299b
            java.lang.String r2 = r4.f10696b
            r1.setText(r2)
            int r1 = r4.f10703i
            if (r1 == 0) goto L8e
            com.apple.android.music.common.views.CustomTextView r1 = r0.f9299b
            android.content.Context r3 = r3.getContext()
            int r2 = r4.f10703i
            int r3 = r3.getColor(r2)
            r1.setTextColor(r3)
            goto La6
        L8e:
            com.apple.android.music.common.views.CustomTextView r1 = r0.f9299b
            android.content.Context r3 = r3.getContext()
            r2 = 2131100658(0x7f0603f2, float:1.7813704E38)
            int r3 = r3.getColor(r2)
            r1.setTextColor(r3)
            goto La6
        L9f:
            com.apple.android.music.common.views.CustomTextView r3 = r0.f9299b
            r1 = 8
            r3.setVisibility(r1)
        La6:
            com.apple.android.music.common.views.CustomTextView r3 = r0.f9300c
            java.lang.String r1 = r4.f10699e
            r3.setText(r1)
            boolean r3 = r4.f10701g
            if (r3 == 0) goto Lb8
            androidx.appcompat.widget.AppCompatRadioButton r3 = r0.f9301d
            r4 = 1
            r3.setChecked(r4)
            return r5
        Lb8:
            androidx.appcompat.widget.AppCompatRadioButton r3 = r0.f9301d
            r3.setChecked(r6)
            return r5
    }
}
