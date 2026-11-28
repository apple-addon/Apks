package androidx.preference;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.view.KeyEvent;
import android.view.View;
import android.widget.SeekBar;
import android.widget.TextView;
import com.apple.android.music.R;
import p462W4.C7415h;
import p462W4.C7416i;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: A0 */
    public final ViewOnKeyListenerC9364b f33459A0;

    /* JADX INFO: renamed from: p0 */
    public int f33460p0;

    /* JADX INFO: renamed from: q0 */
    public int f33461q0;

    /* JADX INFO: renamed from: r0 */
    public int f33462r0;

    /* JADX INFO: renamed from: s0 */
    public int f33463s0;

    /* JADX INFO: renamed from: t0 */
    public boolean f33464t0;

    /* JADX INFO: renamed from: u0 */
    public SeekBar f33465u0;

    /* JADX INFO: renamed from: v0 */
    public TextView f33466v0;

    /* JADX INFO: renamed from: w0 */
    public final boolean f33467w0;

    /* JADX INFO: renamed from: x0 */
    public final boolean f33468x0;

    /* JADX INFO: renamed from: y0 */
    public final boolean f33469y0;

    /* JADX INFO: renamed from: z0 */
    public final C9363a f33470z0;

    /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$a */
    /* JADX INFO: compiled from: MusicApp */
    public class C9363a implements SeekBar.OnSeekBarChangeListener {
        public C9363a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (z10 && (seekBarPreference.f33469y0 || !seekBarPreference.f33464t0)) {
                seekBarPreference.m13256J(seekBar);
                return;
            }
            int i11 = i10 + seekBarPreference.f33461q0;
            TextView textView = seekBarPreference.f33466v0;
            if (textView != null) {
                textView.setText(String.valueOf(i11));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f33464t0 = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            seekBarPreference.f33464t0 = false;
            if (seekBar.getProgress() + seekBarPreference.f33461q0 != seekBarPreference.f33460p0) {
                seekBarPreference.m13256J(seekBar);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$b */
    /* JADX INFO: compiled from: MusicApp */
    public class ViewOnKeyListenerC9364b implements View.OnKeyListener {
        public ViewOnKeyListenerC9364b() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SeekBar seekBar;
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.f33467w0 && (i10 == 21 || i10 == 22)) || i10 == 23 || i10 == 66 || (seekBar = seekBarPreference.f33465u0) == null) {
                return false;
            }
            return seekBar.onKeyDown(i10, keyEvent);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f33470z0 = new C9363a();
        this.f33459A0 = new ViewOnKeyListenerC9364b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C7416i.f25117k, i10, i11);
        this.f33461q0 = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i12 = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i13 = this.f33461q0;
        i12 = i12 < i13 ? i13 : i12;
        if (i12 != this.f33462r0) {
            this.f33462r0 = i12;
            mo13226r();
        }
        int i14 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i14 != this.f33463s0) {
            this.f33463s0 = Math.min(this.f33462r0 - this.f33461q0, Math.abs(i14));
            mo13226r();
        }
        this.f33467w0 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f33468x0 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.f33469y0 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: A */
    public final Parcelable mo13227A() {
        super.mo13227A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f33414T) {
            return absSavedState;
        }
        C9365c c9365c = new C9365c();
        c9365c.f33473a = this.f33460p0;
        c9365c.f33474b = this.f33461q0;
        c9365c.f33475c = this.f33462r0;
        return c9365c;
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: B */
    public final void mo13228B(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        int iIntValue = ((Integer) obj).intValue();
        if (m13240G()) {
            iIntValue = this.f33423b.m9855c().getInt(this.f33447x, iIntValue);
        }
        mo13254H(iIntValue);
    }

    /* JADX INFO: renamed from: H */
    public void mo13254H(int i10) {
        m13255I(i10, true);
    }

    /* JADX INFO: renamed from: I */
    public final void m13255I(int i10, boolean z10) {
        int i11 = this.f33461q0;
        if (i10 < i11) {
            i10 = i11;
        }
        int i12 = this.f33462r0;
        if (i10 > i12) {
            i10 = i12;
        }
        if (i10 != this.f33460p0) {
            this.f33460p0 = i10;
            TextView textView = this.f33466v0;
            if (textView != null) {
                textView.setText(String.valueOf(i10));
            }
            if (m13240G()) {
                int i13 = ~i10;
                if (m13240G()) {
                    i13 = this.f33423b.m9855c().getInt(this.f33447x, i13);
                }
                if (i10 != i13) {
                    SharedPreferences.Editor editorM9854b = this.f33423b.m9854b();
                    editorM9854b.putInt(this.f33447x, i10);
                    if (!this.f33423b.f25092e) {
                        editorM9854b.apply();
                    }
                }
            }
            if (z10) {
                mo13226r();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m13256J(SeekBar seekBar) {
        int progress = seekBar.getProgress() + this.f33461q0;
        if (progress != this.f33460p0) {
            if (m13241a(Integer.valueOf(progress))) {
                m13255I(progress, false);
                return;
            }
            seekBar.setProgress(this.f33460p0 - this.f33461q0);
            int i10 = this.f33460p0;
            TextView textView = this.f33466v0;
            if (textView != null) {
                textView.setText(String.valueOf(i10));
            }
        }
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: v */
    public void mo9847v(C7415h c7415h) {
        super.mo9847v(c7415h);
        c7415h.f33718a.setOnKeyListener(this.f33459A0);
        this.f33465u0 = (SeekBar) c7415h.m9857s(R.id.seekbar);
        TextView textView = (TextView) c7415h.m9857s(R.id.seekbar_value);
        this.f33466v0 = textView;
        if (this.f33468x0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.f33466v0 = null;
        }
        SeekBar seekBar = this.f33465u0;
        if (seekBar == null) {
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.f33470z0);
        this.f33465u0.setMax(this.f33462r0 - this.f33461q0);
        int i10 = this.f33463s0;
        if (i10 != 0) {
            this.f33465u0.setKeyProgressIncrement(i10);
        } else {
            this.f33463s0 = this.f33465u0.getKeyProgressIncrement();
        }
        this.f33465u0.setProgress(this.f33460p0 - this.f33461q0);
        int i11 = this.f33460p0;
        TextView textView2 = this.f33466v0;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i11));
        }
        this.f33465u0.setEnabled(mo13245q());
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: y */
    public final Object mo13231y(TypedArray typedArray, int i10) {
        return Integer.valueOf(typedArray.getInt(i10, 0));
    }

    @Override // androidx.preference.Preference
    /* JADX INFO: renamed from: z */
    public final void mo13232z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(C9365c.class)) {
            super.mo13232z(parcelable);
            return;
        }
        C9365c c9365c = (C9365c) parcelable;
        super.mo13232z(c9365c.getSuperState());
        this.f33460p0 = c9365c.f33473a;
        this.f33461q0 = c9365c.f33474b;
        this.f33462r0 = c9365c.f33475c;
        mo13226r();
    }

    /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class C9365c extends Preference.C9357b {
        public static final Parcelable.Creator<C9365c> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        public int f33473a;

        /* JADX INFO: renamed from: b */
        public int f33474b;

        /* JADX INFO: renamed from: c */
        public int f33475c;

        /* JADX INFO: renamed from: androidx.preference.SeekBarPreference$c$a */
        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<C9365c> {
            @Override // android.os.Parcelable.Creator
            public final C9365c createFromParcel(Parcel parcel) {
                return new C9365c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final C9365c[] newArray(int i10) {
                return new C9365c[i10];
            }
        }

        public C9365c(Parcel parcel) {
            super(parcel);
            this.f33473a = parcel.readInt();
            this.f33474b = parcel.readInt();
            this.f33475c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f33473a);
            parcel.writeInt(this.f33474b);
            parcel.writeInt(this.f33475c);
        }

        public C9365c() {
            super(AbsSavedState.EMPTY_STATE);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0);
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.seekBarPreferenceStyle);
    }

    public SeekBarPreference(Context context) {
        this(context, null);
    }
}
