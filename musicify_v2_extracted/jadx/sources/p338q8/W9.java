package p338q8;

import U8.b;
import U8.c;
import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.f;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.BR;
import com.apple.android.music.player.NowPlayingContentView;
import com.apple.android.music.player.Y0;
import com.apple.android.music.player.e1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class W9 extends V9 implements c.a, b.a {

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final SparseIntArray f71440A0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public final c f71441v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public final b f71442w0;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public final b f71443x0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public final b f71444y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f71445z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f71440A0 = sparseIntArray;
        sparseIntArray.put(R.id.video_surface_container, 8);
        sparseIntArray.put(R.id.miniplayer_text_container, 9);
        sparseIntArray.put(R.id.buttons_container, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public W9(f fVar, View view) {
        Object[] objArrC = ViewDataBinding.C(fVar, view, 11, null, f71440A0);
        CustomTextView customTextView = (CustomTextView) objArrC[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrC[1];
        View view2 = (View) objArrC[7];
        View view3 = (View) objArrC[6];
        CustomTextView customTextView2 = (CustomTextView) objArrC[4];
        FrameLayout frameLayout = (FrameLayout) objArrC[0];
        CustomTextView customTextView3 = (CustomTextView) objArrC[3];
        super(fVar, view, null, null, null, customTextView, null, constraintLayout, view2, view3, customTextView2, frameLayout, customTextView3, null, null, (NowPlayingContentView) objArrC[2], (CardView) objArrC[8]);
        this.f71445z0 = -1L;
        k(InterfaceC5979kb.class);
        this.f71357a0.setTag(null);
        this.f71359c0.setTag(null);
        this.f71360d0.setTag(null);
        this.f71361e0.setTag(null);
        this.f71362f0.setTag(null);
        this.f71363g0.setTag(null);
        this.f71364h0.setTag(null);
        this.f71367k0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f71441v0 = new c(this, 2);
        this.f71442w0 = new b(this, 3);
        this.f71443x0 = new b(this, 4);
        this.f71444y0 = new b(this, 1);
        x();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f71445z0 |= 1;
                }
                return true;
            }
            if (i11 == 275) {
                synchronized (this) {
                    this.f71445z0 |= 512;
                }
                return true;
            }
            if (i11 != 326) {
                return false;
            }
            synchronized (this) {
                this.f71445z0 |= 1024;
            }
            return true;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.f71445z0 |= 4;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f71445z0 |= 2;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f71445z0 |= 2048;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f71445z0 |= 4096;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f71445z0 |= 8192;
        }
        return true;
    }

    @Override // U8.b.a
    public final void a(View view, int i10) {
        if (i10 == 1) {
            e1 e1Var = this.f71369m0;
            if (e1Var != null) {
                e1Var.z0();
                return;
            }
            return;
        }
        if (i10 == 3) {
            e1 e1Var2 = this.f71369m0;
            PlaybackItem playbackItem = this.f71370n0;
            if (e1Var2 != null) {
                e1Var2.D0(playbackItem);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        e1 e1Var3 = this.f71369m0;
        PlaybackItem playbackItem2 = this.f71370n0;
        if (e1Var3 != null) {
            e1Var3.C0(playbackItem2);
        }
    }

    @Override // U8.c.a
    public final boolean c(View view) {
        e1 e1Var = this.f71369m0;
        PlaybackItem playbackItem = this.f71370n0;
        if (e1Var != null) {
            return e1Var.s(0, view, playbackItem);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean j0(int i10, Object obj) {
        if (330 == i10) {
            u0((Y0) obj);
            return true;
        }
        if (453 == i10) {
            w0((ColorStateList) obj);
            return true;
        }
        if (92 == i10) {
            p0((PlaybackItem) obj);
            return true;
        }
        if (369 == i10) {
            v0((Integer) obj);
            return true;
        }
        if (306 == i10) {
            s0((String) obj);
            return true;
        }
        if (91 == i10) {
            o0((CollectionItemView) obj);
            return true;
        }
        if (307 == i10) {
            t0((String) obj);
            return true;
        }
        if (95 == i10) {
            q0((e1) obj);
            return true;
        }
        if (267 != i10) {
            return false;
        }
        r0((Integer) obj);
        return true;
    }

    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: com.apple.android.music.model.PlaybackItem
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r10v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r10v0 ??, new type: com.apple.android.music.model.PlaybackItem
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v10 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v10 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v13 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v13 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v9 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r23v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v9 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v15 ??, new type: com.apple.android.music.player.E0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r3v15 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r3v15 ??, new type: com.apple.android.music.player.E0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.calculateFromBounds(TypeInferenceVisitor.java:147)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.setBestType(TypeInferenceVisitor.java:125)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.lambda$runTypePropagation$2(TypeInferenceVisitor.java:103)
    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.runTypePropagation(TypeInferenceVisitor.java:103)
    	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:75)
    Caused by: java.lang.NullPointerException
     */
    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r23v9 ??, new type: long
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException
        */
    @Override // androidx.databinding.ViewDataBinding
    public final void l() {
        /*
            Method dump skipped, instruction units count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p338q8.W9.l():void");
    }

    @Override // p338q8.V9
    public final void o0(CollectionItemView collectionItemView) {
        n0(2, collectionItemView);
        this.f71371o0 = collectionItemView;
        synchronized (this) {
            this.f71445z0 |= 4;
        }
        notifyPropertyChanged(91);
        b0();
    }

    @Override // p338q8.V9
    public final void p0(PlaybackItem playbackItem) {
        n0(1, playbackItem);
        this.f71370n0 = playbackItem;
        synchronized (this) {
            this.f71445z0 |= 2;
        }
        notifyPropertyChanged(92);
        b0();
    }

    @Override // p338q8.V9
    public final void q0(e1 e1Var) {
        this.f71369m0 = e1Var;
        synchronized (this) {
            this.f71445z0 |= 128;
        }
        notifyPropertyChanged(95);
        b0();
    }

    @Override // p338q8.V9
    public final void r0(Integer num) {
        this.f71375s0 = num;
        synchronized (this) {
            this.f71445z0 |= 256;
        }
        notifyPropertyChanged(BR.labelColor);
        b0();
    }

    @Override // p338q8.V9
    public final void s0(String str) {
        this.f71373q0 = str;
        synchronized (this) {
            this.f71445z0 |= 32;
        }
        notifyPropertyChanged(BR.nrPlayShareParticipants);
        b0();
    }

    @Override // p338q8.V9
    public final void t0(String str) {
        this.f71374r0 = str;
        synchronized (this) {
            this.f71445z0 |= 64;
        }
        notifyPropertyChanged(BR.nrPlayShareParticipantsText);
        b0();
    }

    @Override // p338q8.V9
    public final void u0(Y0 y10) {
        n0(0, y10);
        this.f71372p0 = y10;
        synchronized (this) {
            this.f71445z0 |= 1;
        }
        notifyPropertyChanged(330);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean v() {
        synchronized (this) {
            try {
                return this.f71445z0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p338q8.V9
    public final void v0(Integer num) {
        this.f71376t0 = num;
        synchronized (this) {
            this.f71445z0 |= 16;
        }
        notifyPropertyChanged(BR.secondaryLabelColor);
        b0();
    }

    @Override // p338q8.V9
    public final void w0(ColorStateList colorStateList) {
        this.f71377u0 = colorStateList;
        synchronized (this) {
            this.f71445z0 |= 8;
        }
        notifyPropertyChanged(BR.transportButtonColorStates);
        b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void x() {
        synchronized (this) {
            this.f71445z0 = 16384L;
        }
        b0();
    }
}
