package com.google.android.material.timepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class ChipTextInputComboView extends android.widget.FrameLayout implements android.widget.Checkable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.google.android.material.chip.Chip f55305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.widget.EditText f55306b;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends p365rf.w {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.timepicker.ChipTextInputComboView f55307a;

        public a(com.google.android.material.timepicker.ChipTextInputComboView r1) {
                r0 = this;
                r0.<init>()
                r0.f55307a = r1
                return
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(android.text.Editable r4) {
                r3 = this;
                boolean r0 = android.text.TextUtils.isEmpty(r4)
                java.lang.String r1 = "00"
                com.google.android.material.timepicker.ChipTextInputComboView r3 = r3.f55307a
                if (r0 == 0) goto L14
                com.google.android.material.chip.Chip r4 = r3.f55305a
                java.lang.String r3 = com.google.android.material.timepicker.ChipTextInputComboView.a(r3, r1)
                r4.setText(r3)
                return
            L14:
                java.lang.String r4 = com.google.android.material.timepicker.ChipTextInputComboView.a(r3, r4)
                com.google.android.material.chip.Chip r0 = r3.f55305a
                boolean r2 = android.text.TextUtils.isEmpty(r4)
                if (r2 == 0) goto L24
                java.lang.String r4 = com.google.android.material.timepicker.ChipTextInputComboView.a(r3, r1)
            L24:
                r0.setText(r4)
                return
        }
    }

    public ChipTextInputComboView(android.content.Context r4, android.util.AttributeSet r5) {
            r3 = this;
            r0 = 0
            r3.<init>(r4, r5, r0)
            android.view.LayoutInflater r4 = android.view.LayoutInflater.from(r4)
            r5 = 2131559474(0x7f0d0432, float:1.8744293E38)
            android.view.View r5 = r4.inflate(r5, r3, r0)
            com.google.android.material.chip.Chip r5 = (com.google.android.material.chip.Chip) r5
            r3.f55305a = r5
            java.lang.String r1 = "android.view.View"
            r5.setAccessibilityClassName(r1)
            r1 = 2131559475(0x7f0d0433, float:1.8744295E38)
            android.view.View r4 = r4.inflate(r1, r3, r0)
            com.google.android.material.textfield.TextInputLayout r4 = (com.google.android.material.textfield.TextInputLayout) r4
            android.widget.EditText r1 = r4.getEditText()
            r3.f55306b = r1
            r2 = 4
            r1.setVisibility(r2)
            com.google.android.material.timepicker.ChipTextInputComboView$a r2 = new com.google.android.material.timepicker.ChipTextInputComboView$a
            r2.<init>(r3)
            r1.addTextChangedListener(r2)
            android.content.Context r2 = r3.getContext()
            android.content.res.Resources r2 = r2.getResources()
            android.content.res.Configuration r2 = r2.getConfiguration()
            android.os.LocaleList r2 = r2.getLocales()
            r1.setImeHintLocales(r2)
            r3.addView(r5)
            r3.addView(r4)
            r4 = 2131363676(0x7f0a075c, float:1.8347168E38)
            android.view.View r3 = r3.findViewById(r4)
            android.widget.TextView r3 = (android.widget.TextView) r3
            java.util.WeakHashMap<android.view.View, x2.Q> r4 = p468x2.E.f82782a
            int r4 = android.view.View.generateViewId()
            r1.setId(r4)
            int r4 = r1.getId()
            r3.setLabelFor(r4)
            r1.setSaveEnabled(r0)
            r1.setLongClickable(r0)
            return
    }

    public static java.lang.String a(com.google.android.material.timepicker.ChipTextInputComboView r1, java.lang.CharSequence r2) {
            android.content.res.Resources r1 = r1.getResources()
            java.lang.String r0 = "%02d"
            android.content.res.Configuration r1 = r1.getConfiguration()     // Catch: java.lang.NumberFormatException -> L21
            java.util.Locale r1 = r1.locale     // Catch: java.lang.NumberFormatException -> L21
            java.lang.String r2 = java.lang.String.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L21
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L21
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.NumberFormatException -> L21
            java.lang.Object[] r2 = new java.lang.Object[]{r2}     // Catch: java.lang.NumberFormatException -> L21
            java.lang.String r1 = java.lang.String.format(r1, r0, r2)     // Catch: java.lang.NumberFormatException -> L21
            return r1
        L21:
            r1 = 0
            return r1
    }

    @Override // android.widget.Checkable
    public final boolean isChecked() {
            r0 = this;
            com.google.android.material.chip.Chip r0 = r0.f55305a
            boolean r0 = r0.isChecked()
            return r0
    }

    @Override // android.view.View
    public final void onConfigurationChanged(android.content.res.Configuration r1) {
            r0 = this;
            super.onConfigurationChanged(r1)
            android.content.Context r1 = r0.getContext()
            android.content.res.Resources r1 = r1.getResources()
            android.content.res.Configuration r1 = r1.getConfiguration()
            android.os.LocaleList r1 = r1.getLocales()
            android.widget.EditText r0 = r0.f55306b
            r0.setImeHintLocales(r1)
            return
    }

    @Override // android.widget.Checkable
    public final void setChecked(boolean r4) {
            r3 = this;
            com.google.android.material.chip.Chip r0 = r3.f55305a
            r0.setChecked(r4)
            r1 = 0
            if (r4 == 0) goto La
            r2 = r1
            goto Lb
        La:
            r2 = 4
        Lb:
            android.widget.EditText r3 = r3.f55306b
            r3.setVisibility(r2)
            if (r4 == 0) goto L14
            r1 = 8
        L14:
            r0.setVisibility(r1)
            boolean r4 = r0.isChecked()
            if (r4 == 0) goto L29
            r3.requestFocus()
            R2.j r4 = new R2.j
            r0 = 1
            r4.<init>(r3, r0)
            r3.post(r4)
        L29:
            return
    }

    @Override // android.view.View
    public final void setOnClickListener(android.view.View.OnClickListener r1) {
            r0 = this;
            com.google.android.material.chip.Chip r0 = r0.f55305a
            r0.setOnClickListener(r1)
            return
    }

    @Override // android.view.View
    public final void setTag(int r1, java.lang.Object r2) {
            r0 = this;
            com.google.android.material.chip.Chip r0 = r0.f55305a
            r0.setTag(r1, r2)
            return
    }

    @Override // android.widget.Checkable
    public final void toggle() {
            r0 = this;
            com.google.android.material.chip.Chip r0 = r0.f55305a
            r0.toggle()
            return
    }
}
