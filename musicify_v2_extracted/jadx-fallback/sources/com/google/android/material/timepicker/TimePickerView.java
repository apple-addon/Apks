package com.google.android.material.timepicker;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class TimePickerView extends androidx.constraintlayout.widget.ConstraintLayout {

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final /* synthetic */ int f55337V = 0;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final com.google.android.material.chip.Chip f55338U;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.view.View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.timepicker.TimePickerView f55339a;

        public a(com.google.android.material.timepicker.TimePickerView r1) {
                r0 = this;
                r0.<init>()
                r0.f55339a = r1
                return
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(android.view.View r1) {
                r0 = this;
                int r1 = com.google.android.material.timepicker.TimePickerView.f55337V
                com.google.android.material.timepicker.TimePickerView r0 = r0.f55339a
                r0.getClass()
                return
        }
    }

    public TimePickerView(android.content.Context r5, android.util.AttributeSet r6) {
            r4 = this;
            r0 = 0
            r4.<init>(r5, r6, r0)
            com.google.android.material.timepicker.TimePickerView$a r6 = new com.google.android.material.timepicker.TimePickerView$a
            r6.<init>(r4)
            android.view.LayoutInflater r5 = android.view.LayoutInflater.from(r5)
            r0 = 2131559476(0x7f0d0434, float:1.8744297E38)
            r5.inflate(r0, r4)
            r5 = 2131363668(0x7f0a0754, float:1.8347151E38)
            android.view.View r5 = r4.findViewById(r5)
            com.google.android.material.timepicker.ClockFaceView r5 = (com.google.android.material.timepicker.ClockFaceView) r5
            r5 = 2131363673(0x7f0a0759, float:1.8347161E38)
            android.view.View r5 = r4.findViewById(r5)
            com.google.android.material.button.MaterialButtonToggleGroup r5 = (com.google.android.material.button.MaterialButtonToggleGroup) r5
            com.google.android.material.timepicker.b r0 = new com.google.android.material.timepicker.b
            r0.<init>(r4)
            java.util.LinkedHashSet<com.google.android.material.button.MaterialButtonToggleGroup$d> r5 = r5.f54471c
            r5.add(r0)
            r5 = 2131363679(0x7f0a075f, float:1.8347174E38)
            android.view.View r5 = r4.findViewById(r5)
            com.google.android.material.chip.Chip r5 = (com.google.android.material.chip.Chip) r5
            r0 = 2131363675(0x7f0a075b, float:1.8347166E38)
            android.view.View r0 = r4.findViewById(r0)
            com.google.android.material.chip.Chip r0 = (com.google.android.material.chip.Chip) r0
            r4.f55338U = r0
            r1 = 2131363669(0x7f0a0755, float:1.8347153E38)
            android.view.View r1 = r4.findViewById(r1)
            com.google.android.material.timepicker.ClockHandView r1 = (com.google.android.material.timepicker.ClockHandView) r1
            android.view.GestureDetector r1 = new android.view.GestureDetector
            android.content.Context r2 = r4.getContext()
            com.google.android.material.timepicker.c r3 = new com.google.android.material.timepicker.c
            r3.<init>(r4)
            r1.<init>(r2, r3)
            com.google.android.material.timepicker.d r4 = new com.google.android.material.timepicker.d
            r4.<init>(r1)
            r5.setOnTouchListener(r4)
            r0.setOnTouchListener(r4)
            r4 = 12
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1 = 2131364272(0x7f0a09b0, float:1.8348376E38)
            r5.setTag(r1, r4)
            r4 = 10
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.setTag(r1, r4)
            r5.setOnClickListener(r6)
            r0.setOnClickListener(r6)
            java.lang.String r4 = "android.view.View"
            r5.setAccessibilityClassName(r4)
            r0.setAccessibilityClassName(r4)
            return
    }

    @Override // android.view.View
    public final void onVisibilityChanged(android.view.View r1, int r2) {
            r0 = this;
            super.onVisibilityChanged(r1, r2)
            if (r1 != r0) goto Le
            if (r2 != 0) goto Le
            com.google.android.material.chip.Chip r0 = r0.f55338U
            r1 = 8
            r0.sendAccessibilityEvent(r1)
        Le:
            return
    }
}
