package p829q8;

import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.NowPlayingContentView;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.W9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22252W9 extends AbstractC22235V9 implements ViewOnLongClickListenerC6670c.a, ViewOnClickListenerC6669b.a {

    /* JADX INFO: renamed from: A0 */
    public static final SparseIntArray f73148A0;

    /* JADX INFO: renamed from: v0 */
    public final ViewOnLongClickListenerC6670c f73149v0;

    /* JADX INFO: renamed from: w0 */
    public final ViewOnClickListenerC6669b f73150w0;

    /* JADX INFO: renamed from: x0 */
    public final ViewOnClickListenerC6669b f73151x0;

    /* JADX INFO: renamed from: y0 */
    public final ViewOnClickListenerC6669b f73152y0;

    /* JADX INFO: renamed from: z0 */
    public long f73153z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73148A0 = sparseIntArray;
        sparseIntArray.put(R.id.video_surface_container, 8);
        sparseIntArray.put(R.id.miniplayer_text_container, 9);
        sparseIntArray.put(R.id.buttons_container, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22252W9(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 11, null, f73148A0);
        CustomTextView customTextView = (CustomTextView) objArrM11671C[5];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[1];
        View view2 = (View) objArrM11671C[7];
        View view3 = (View) objArrM11671C[6];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[4];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[3];
        super(interfaceC8877f, view, null, null, null, customTextView, null, constraintLayout, view2, view3, customTextView2, frameLayout, customTextView3, null, null, (NowPlayingContentView) objArrM11671C[2], (CardView) objArrM11671C[8]);
        this.f73153z0 = -1L;
        m11689k(InterfaceC22502kb.class);
        this.f73065a0.setTag(null);
        this.f73067c0.setTag(null);
        this.f73068d0.setTag(null);
        this.f73069e0.setTag(null);
        this.f73070f0.setTag(null);
        this.f73071g0.setTag(null);
        this.f73072h0.setTag(null);
        this.f73075k0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73149v0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73150w0 = new ViewOnClickListenerC6669b(this, 3);
        this.f73151x0 = new ViewOnClickListenerC6669b(this, 4);
        this.f73152y0 = new ViewOnClickListenerC6669b(this, 1);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f73153z0 |= 1;
                }
                return true;
            }
            if (i11 == 275) {
                synchronized (this) {
                    this.f73153z0 |= 512;
                }
                return true;
            }
            if (i11 != 326) {
                return false;
            }
            synchronized (this) {
                this.f73153z0 |= 1024;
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
                this.f73153z0 |= 4;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73153z0 |= 2;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73153z0 |= 2048;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73153z0 |= 4096;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73153z0 |= 8192;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        if (i10 == 1) {
            C13655e1 c13655e1 = this.f73077m0;
            if (c13655e1 != null) {
                c13655e1.m17307z0();
                return;
            }
            return;
        }
        if (i10 == 3) {
            C13655e1 c13655e2 = this.f73077m0;
            PlaybackItem playbackItem = this.f73078n0;
            if (c13655e2 != null) {
                c13655e2.m17302D0(playbackItem);
                return;
            }
            return;
        }
        if (i10 != 4) {
            return;
        }
        C13655e1 c13655e3 = this.f73077m0;
        PlaybackItem playbackItem2 = this.f73078n0;
        if (c13655e3 != null) {
            c13655e3.m17301C0(playbackItem2);
        }
    }

    @Override // p427U8.ViewOnLongClickListenerC6670c.a
    /* JADX INFO: renamed from: c */
    public final boolean mo9031c(View view) {
        C13655e1 c13655e1 = this.f73077m0;
        PlaybackItem playbackItem = this.f73078n0;
        if (c13655e1 != null) {
            return c13655e1.mo15846s(0, view, playbackItem);
        }
        return false;
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: j0 */
    public final boolean mo11688j0(int i10, Object obj) {
        if (330 == i10) {
            mo28814u0((C13638Y0) obj);
            return true;
        }
        if (453 == i10) {
            mo28816w0((ColorStateList) obj);
            return true;
        }
        if (92 == i10) {
            mo28809p0((PlaybackItem) obj);
            return true;
        }
        if (369 == i10) {
            mo28815v0((Integer) obj);
            return true;
        }
        if (306 == i10) {
            mo28812s0((String) obj);
            return true;
        }
        if (91 == i10) {
            mo28808o0((CollectionItemView) obj);
            return true;
        }
        if (307 == i10) {
            mo28813t0((String) obj);
            return true;
        }
        if (95 == i10) {
            mo28810q0((C13655e1) obj);
            return true;
        }
        if (267 != i10) {
            return false;
        }
        mo28811r0((Integer) obj);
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
    /* JADX INFO: renamed from: l */
    public final void mo11691l() {
        /*
            Method dump skipped, instruction units count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p829q8.C22252W9.mo11691l():void");
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: o0 */
    public final void mo28808o0(CollectionItemView collectionItemView) {
        m11695n0(2, collectionItemView);
        this.f73079o0 = collectionItemView;
        synchronized (this) {
            this.f73153z0 |= 4;
        }
        notifyPropertyChanged(91);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: p0 */
    public final void mo28809p0(PlaybackItem playbackItem) {
        m11695n0(1, playbackItem);
        this.f73078n0 = playbackItem;
        synchronized (this) {
            this.f73153z0 |= 2;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: q0 */
    public final void mo28810q0(C13655e1 c13655e1) {
        this.f73077m0 = c13655e1;
        synchronized (this) {
            this.f73153z0 |= 128;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: r0 */
    public final void mo28811r0(Integer num) {
        this.f73083s0 = num;
        synchronized (this) {
            this.f73153z0 |= 256;
        }
        notifyPropertyChanged(C13449BR.labelColor);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: s0 */
    public final void mo28812s0(String str) {
        this.f73081q0 = str;
        synchronized (this) {
            this.f73153z0 |= 32;
        }
        notifyPropertyChanged(C13449BR.nrPlayShareParticipants);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: t0 */
    public final void mo28813t0(String str) {
        this.f73082r0 = str;
        synchronized (this) {
            this.f73153z0 |= 64;
        }
        notifyPropertyChanged(C13449BR.nrPlayShareParticipantsText);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: u0 */
    public final void mo28814u0(C13638Y0 c13638y0) {
        m11695n0(0, c13638y0);
        this.f73080p0 = c13638y0;
        synchronized (this) {
            this.f73153z0 |= 1;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73153z0 != 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: v0 */
    public final void mo28815v0(Integer num) {
        this.f73084t0 = num;
        synchronized (this) {
            this.f73153z0 |= 16;
        }
        notifyPropertyChanged(C13449BR.secondaryLabelColor);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: w0 */
    public final void mo28816w0(ColorStateList colorStateList) {
        this.f73085u0 = colorStateList;
        synchronized (this) {
            this.f73153z0 |= 8;
        }
        notifyPropertyChanged(C13449BR.transportButtonColorStates);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73153z0 = 16384L;
        }
        m11684b0();
    }
}
