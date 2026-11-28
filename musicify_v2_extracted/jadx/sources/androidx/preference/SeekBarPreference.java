package androidx.preference;

import W4.h;
import W4.i;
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

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class SeekBarPreference extends Preference {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public final b f32958A0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public int f32959p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public int f32960q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public int f32961r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public int f32962s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public boolean f32963t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public SeekBar f32964u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public TextView f32965v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final boolean f32966w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final boolean f32967x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final boolean f32968y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public final a f32969z0;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements SeekBar.OnSeekBarChangeListener {
        public a() {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onProgressChanged(SeekBar seekBar, int i10, boolean z10) {
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if (z10 && (seekBarPreference.f32968y0 || !seekBarPreference.f32963t0)) {
                seekBarPreference.J(seekBar);
                return;
            }
            int i11 = i10 + seekBarPreference.f32960q0;
            TextView textView = seekBarPreference.f32965v0;
            if (textView != null) {
                textView.setText(String.valueOf(i11));
            }
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStartTrackingTouch(SeekBar seekBar) {
            SeekBarPreference.this.f32963t0 = true;
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public final void onStopTrackingTouch(SeekBar seekBar) {
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            seekBarPreference.f32963t0 = false;
            if (seekBar.getProgress() + seekBarPreference.f32960q0 != seekBarPreference.f32959p0) {
                seekBarPreference.J(seekBar);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class b implements View.OnKeyListener {
        public b() {
        }

        @Override // android.view.View.OnKeyListener
        public final boolean onKey(View view, int i10, KeyEvent keyEvent) {
            SeekBar seekBar;
            if (keyEvent.getAction() != 0) {
                return false;
            }
            SeekBarPreference seekBarPreference = SeekBarPreference.this;
            if ((!seekBarPreference.f32966w0 && (i10 == 21 || i10 == 22)) || i10 == 23 || i10 == 66 || (seekBar = seekBarPreference.f32964u0) == null) {
                return false;
            }
            return seekBar.onKeyDown(i10, keyEvent);
        }
    }

    public SeekBarPreference(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f32969z0 = new a();
        this.f32958A0 = new b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, i.f24788k, i10, i11);
        this.f32960q0 = typedArrayObtainStyledAttributes.getInt(3, 0);
        int i12 = typedArrayObtainStyledAttributes.getInt(1, 100);
        int i13 = this.f32960q0;
        i12 = i12 < i13 ? i13 : i12;
        if (i12 != this.f32961r0) {
            this.f32961r0 = i12;
            r();
        }
        int i14 = typedArrayObtainStyledAttributes.getInt(4, 0);
        if (i14 != this.f32962s0) {
            this.f32962s0 = Math.min(this.f32961r0 - this.f32960q0, Math.abs(i14));
            r();
        }
        this.f32966w0 = typedArrayObtainStyledAttributes.getBoolean(2, true);
        this.f32967x0 = typedArrayObtainStyledAttributes.getBoolean(5, false);
        this.f32968y0 = typedArrayObtainStyledAttributes.getBoolean(6, false);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.preference.Preference
    public final Parcelable A() {
        super.A();
        AbsSavedState absSavedState = AbsSavedState.EMPTY_STATE;
        if (this.f32914T) {
            return absSavedState;
        }
        c cVar = new c();
        cVar.f32972a = this.f32959p0;
        cVar.f32973b = this.f32960q0;
        cVar.f32974c = this.f32961r0;
        return cVar;
    }

    @Override // androidx.preference.Preference
    public final void B(Object obj) {
        if (obj == null) {
            obj = 0;
        }
        int iIntValue = ((Integer) obj).intValue();
        if (G()) {
            iIntValue = this.f32923b.c().getInt(this.f32946x, iIntValue);
        }
        H(iIntValue);
    }

    public void H(int i10) {
        I(i10, true);
    }

    public final void I(int i10, boolean z10) {
        int i11 = this.f32960q0;
        if (i10 < i11) {
            i10 = i11;
        }
        int i12 = this.f32961r0;
        if (i10 > i12) {
            i10 = i12;
        }
        if (i10 != this.f32959p0) {
            this.f32959p0 = i10;
            TextView textView = this.f32965v0;
            if (textView != null) {
                textView.setText(String.valueOf(i10));
            }
            if (G()) {
                int i13 = ~i10;
                if (G()) {
                    i13 = this.f32923b.c().getInt(this.f32946x, i13);
                }
                if (i10 != i13) {
                    SharedPreferences.Editor editorB = this.f32923b.b();
                    editorB.putInt(this.f32946x, i10);
                    if (!this.f32923b.f24764e) {
                        editorB.apply();
                    }
                }
            }
            if (z10) {
                r();
            }
        }
    }

    public final void J(SeekBar seekBar) {
        int progress = seekBar.getProgress() + this.f32960q0;
        if (progress != this.f32959p0) {
            if (a(Integer.valueOf(progress))) {
                I(progress, false);
                return;
            }
            seekBar.setProgress(this.f32959p0 - this.f32960q0);
            int i10 = this.f32959p0;
            TextView textView = this.f32965v0;
            if (textView != null) {
                textView.setText(String.valueOf(i10));
            }
        }
    }

    @Override // androidx.preference.Preference
    public void v(h hVar) {
        super.v(hVar);
        hVar.f33215a.setOnKeyListener(this.f32958A0);
        this.f32964u0 = (SeekBar) hVar.s(R.id.seekbar);
        TextView textView = (TextView) hVar.s(R.id.seekbar_value);
        this.f32965v0 = textView;
        if (this.f32967x0) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
            this.f32965v0 = null;
        }
        SeekBar seekBar = this.f32964u0;
        if (seekBar == null) {
            return;
        }
        seekBar.setOnSeekBarChangeListener(this.f32969z0);
        this.f32964u0.setMax(this.f32961r0 - this.f32960q0);
        int i10 = this.f32962s0;
        if (i10 != 0) {
            this.f32964u0.setKeyProgressIncrement(i10);
        } else {
            this.f32962s0 = this.f32964u0.getKeyProgressIncrement();
        }
        this.f32964u0.setProgress(this.f32959p0 - this.f32960q0);
        int i11 = this.f32959p0;
        TextView textView2 = this.f32965v0;
        if (textView2 != null) {
            textView2.setText(String.valueOf(i11));
        }
        this.f32964u0.setEnabled(q());
    }

    @Override // androidx.preference.Preference
    public final Object y(TypedArray typedArray, int i10) {
        return Integer.valueOf(typedArray.getInt(i10, 0));
    }

    @Override // androidx.preference.Preference
    public final void z(Parcelable parcelable) {
        if (!parcelable.getClass().equals(c.class)) {
            super.z(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.z(cVar.getSuperState());
        this.f32959p0 = cVar.f32972a;
        this.f32960q0 = cVar.f32973b;
        this.f32961r0 = cVar.f32974c;
        r();
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends Preference.b {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f32972a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f32973b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f32974c;

        /* JADX INFO: compiled from: MusicApp */
        public class a implements Parcelable.Creator<c> {
            @Override // android.os.Parcelable.Creator
            public final c createFromParcel(Parcel parcel) {
                return new c(parcel);
            }

            @Override // android.os.Parcelable.Creator
            public final c[] newArray(int i10) {
                return new c[i10];
            }
        }

        public c(Parcel parcel) {
            super(parcel);
            this.f32972a = parcel.readInt();
            this.f32973b = parcel.readInt();
            this.f32974c = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.f32972a);
            parcel.writeInt(this.f32973b);
            parcel.writeInt(this.f32974c);
        }

        public c() {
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
