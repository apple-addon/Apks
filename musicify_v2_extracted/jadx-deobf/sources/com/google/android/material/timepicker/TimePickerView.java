package com.google.android.material.timepicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.apple.android.music.R;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.chip.Chip;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
class TimePickerView extends ConstraintLayout {

    /* JADX INFO: renamed from: V */
    public static final /* synthetic */ int f56810V = 0;

    /* JADX INFO: renamed from: U */
    public final Chip f56811U;

    /* JADX INFO: renamed from: com.google.android.material.timepicker.TimePickerView$a */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnClickListenerC17695a implements View.OnClickListener {
        public ViewOnClickListenerC17695a() {
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            int i10 = TimePickerView.f56810V;
            TimePickerView.this.getClass();
        }
    }

    public TimePickerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        ViewOnClickListenerC17695a viewOnClickListenerC17695a = new ViewOnClickListenerC17695a();
        LayoutInflater.from(context).inflate(R.layout.material_timepicker, this);
        MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) findViewById(R.id.material_clock_period_toggle);
        materialButtonToggleGroup.f55924c.add(new MaterialButtonToggleGroup.InterfaceC17570d() { // from class: com.google.android.material.timepicker.b
            @Override // com.google.android.material.button.MaterialButtonToggleGroup.InterfaceC17570d
            /* JADX INFO: renamed from: a */
            public final void mo22270a() {
                int i10 = TimePickerView.f56810V;
                this.f56816a.getClass();
            }
        });
        Chip chip = (Chip) findViewById(R.id.material_minute_tv);
        Chip chip2 = (Chip) findViewById(R.id.material_hour_tv);
        this.f56811U = chip2;
        ViewOnTouchListenerC17699d viewOnTouchListenerC17699d = new ViewOnTouchListenerC17699d(new GestureDetector(getContext(), new C17698c(this)));
        chip.setOnTouchListener(viewOnTouchListenerC17699d);
        chip2.setOnTouchListener(viewOnTouchListenerC17699d);
        chip.setTag(R.id.selection_type, 12);
        chip2.setTag(R.id.selection_type, 10);
        chip.setOnClickListener(viewOnClickListenerC17695a);
        chip2.setOnClickListener(viewOnClickListenerC17695a);
        chip.setAccessibilityClassName("android.view.View");
        chip2.setAccessibilityClassName("android.view.View");
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i10) {
        super.onVisibilityChanged(view, i10);
        if (view == this && i10 == 0) {
            this.f56811U.sendAccessibilityEvent(8);
        }
    }
}
