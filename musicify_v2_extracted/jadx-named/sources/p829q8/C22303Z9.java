package p829q8;

import android.content.res.ColorStateList;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.InterfaceC8877f;
import androidx.databinding.ViewDataBinding;
import com.apple.android.music.R;
import com.apple.android.music.common.fragment.MusicContentFragment;
import com.apple.android.music.common.views.CustomTextView;
import com.apple.android.music.model.CollectionItemView;
import com.apple.android.music.model.PlaybackItem;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.player.C13638Y0;
import com.apple.android.music.player.C13655e1;
import com.apple.android.music.player.NowPlayingContentView;
import p427U8.ViewOnClickListenerC6669b;
import p427U8.ViewOnLongClickListenerC6670c;

/* JADX INFO: renamed from: q8.Z9 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C22303Z9 extends AbstractC22235V9 implements ViewOnClickListenerC6669b.a, ViewOnLongClickListenerC6670c.a {

    /* JADX INFO: renamed from: G0 */
    public static final SparseIntArray f73429G0;

    /* JADX INFO: renamed from: A0 */
    public final ViewOnLongClickListenerC6670c f73430A0;

    /* JADX INFO: renamed from: B0 */
    public final ViewOnClickListenerC6669b f73431B0;

    /* JADX INFO: renamed from: C0 */
    public final ViewOnClickListenerC6669b f73432C0;

    /* JADX INFO: renamed from: D0 */
    public final ViewOnClickListenerC6669b f73433D0;

    /* JADX INFO: renamed from: E0 */
    public final ViewOnClickListenerC6669b f73434E0;

    /* JADX INFO: renamed from: F0 */
    public long f73435F0;

    /* JADX INFO: renamed from: v0 */
    public final ViewOnClickListenerC6669b f73436v0;

    /* JADX INFO: renamed from: w0 */
    public final ViewOnClickListenerC6669b f73437w0;

    /* JADX INFO: renamed from: x0 */
    public final ViewOnClickListenerC6669b f73438x0;

    /* JADX INFO: renamed from: y0 */
    public final ViewOnClickListenerC6669b f73439y0;

    /* JADX INFO: renamed from: z0 */
    public final ViewOnClickListenerC6669b f73440z0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        f73429G0 = sparseIntArray;
        sparseIntArray.put(R.id.buttons_container, 14);
        sparseIntArray.put(R.id.video_surface_container, 15);
        sparseIntArray.put(R.id.miniplayer_text_container, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C22303Z9(InterfaceC8877f interfaceC8877f, View view) {
        Object[] objArrM11671C = ViewDataBinding.m11671C(interfaceC8877f, view, 17, null, f73429G0);
        ImageView imageView = (ImageView) objArrM11671C[6];
        ImageView imageView2 = (ImageView) objArrM11671C[2];
        ImageView imageView3 = (ImageView) objArrM11671C[12];
        CustomTextView customTextView = (CustomTextView) objArrM11671C[10];
        ImageView imageView4 = (ImageView) objArrM11671C[3];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrM11671C[1];
        View view2 = (View) objArrM11671C[5];
        View view3 = (View) objArrM11671C[4];
        CustomTextView customTextView2 = (CustomTextView) objArrM11671C[9];
        FrameLayout frameLayout = (FrameLayout) objArrM11671C[0];
        CustomTextView customTextView3 = (CustomTextView) objArrM11671C[8];
        super(interfaceC8877f, view, imageView, imageView2, imageView3, customTextView, imageView4, constraintLayout, view2, view3, customTextView2, frameLayout, customTextView3, (ImageView) objArrM11671C[11], (ImageView) objArrM11671C[13], (NowPlayingContentView) objArrM11671C[7], (CardView) objArrM11671C[15]);
        this.f73435F0 = -1L;
        m11689k(InterfaceC22502kb.class);
        this.f73062X.setTag(null);
        this.f73063Y.setTag(null);
        this.f73064Z.setTag(null);
        this.f73065a0.setTag(null);
        this.f73066b0.setTag(null);
        this.f73067c0.setTag(null);
        this.f73068d0.setTag(null);
        this.f73069e0.setTag(null);
        this.f73070f0.setTag(null);
        this.f73071g0.setTag(null);
        this.f73072h0.setTag(null);
        this.f73073i0.setTag(null);
        this.f73074j0.setTag(null);
        this.f73075k0.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.f73436v0 = new ViewOnClickListenerC6669b(this, 8);
        this.f73437w0 = new ViewOnClickListenerC6669b(this, 9);
        this.f73438x0 = new ViewOnClickListenerC6669b(this, 6);
        this.f73439y0 = new ViewOnClickListenerC6669b(this, 1);
        this.f73440z0 = new ViewOnClickListenerC6669b(this, 7);
        this.f73430A0 = new ViewOnLongClickListenerC6670c(this, 2);
        this.f73431B0 = new ViewOnClickListenerC6669b(this, 4);
        this.f73432C0 = new ViewOnClickListenerC6669b(this, 5);
        this.f73433D0 = new ViewOnClickListenerC6669b(this, 10);
        this.f73434E0 = new ViewOnClickListenerC6669b(this, 3);
        mo11697x();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: S */
    public final boolean mo11682S(int i10, int i11, Object obj) {
        if (i10 == 0) {
            if (i11 == 0) {
                synchronized (this) {
                    this.f73435F0 |= 1;
                }
                return true;
            }
            if (i11 == 275) {
                synchronized (this) {
                    this.f73435F0 |= 512;
                }
                return true;
            }
            if (i11 != 326) {
                return false;
            }
            synchronized (this) {
                this.f73435F0 |= 1024;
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
                this.f73435F0 |= 4;
            }
            return true;
        }
        if (i11 == 0) {
            synchronized (this) {
                this.f73435F0 |= 2;
            }
            return true;
        }
        if (i11 == 190) {
            synchronized (this) {
                this.f73435F0 |= 2048;
            }
            return true;
        }
        if (i11 == 441) {
            synchronized (this) {
                this.f73435F0 |= 4096;
            }
            return true;
        }
        if (i11 != 137) {
            return false;
        }
        synchronized (this) {
            this.f73435F0 |= 8192;
        }
        return true;
    }

    @Override // p427U8.ViewOnClickListenerC6669b.a
    /* JADX INFO: renamed from: a */
    public final void mo9030a(View view, int i10) {
        MusicContentFragment musicContentFragmentM17297x0;
        MusicContentFragment musicContentFragmentM17297x1;
        View view2 = this.f31017d;
        switch (i10) {
            case 1:
                C13655e1 c13655e1 = this.f73077m0;
                if (c13655e1 != null) {
                    c13655e1.m17307z0();
                }
                break;
            case 3:
                C13655e1 c13655e2 = this.f73077m0;
                if (c13655e2 != null) {
                    c13655e2.mo15842h(view);
                }
                break;
            case 4:
                C13655e1 c13655e3 = this.f73077m0;
                PlaybackItem playbackItem = this.f73078n0;
                if (c13655e3 != null) {
                    c13655e3.m17303E0(playbackItem);
                }
                break;
            case 5:
                C13655e1 c13655e4 = this.f73077m0;
                PlaybackItem playbackItem2 = this.f73078n0;
                if (c13655e4 != null) {
                    c13655e4.m17302D0(playbackItem2);
                }
                break;
            case 6:
                C13655e1 c13655e5 = this.f73077m0;
                PlaybackItem playbackItem3 = this.f73078n0;
                if (c13655e5 != null) {
                    c13655e5.m17301C0(playbackItem3);
                }
                break;
            case 7:
                C13655e1 c13655e6 = this.f73077m0;
                if (c13655e6 != null) {
                    c13655e6.mo15842h(view);
                }
                break;
            case 8:
                C13655e1 c13655e7 = this.f73077m0;
                CollectionItemView collectionItemView = this.f73079o0;
                PlaybackItem playbackItem4 = this.f73078n0;
                if (c13655e7 != null) {
                    c13655e7.m17300B0(view2.getContext(), playbackItem4, collectionItemView);
                }
                break;
            case 9:
                if (this.f73077m0 != null && (musicContentFragmentM17297x0 = C13655e1.m17297x0(view2.getContext())) != null) {
                    musicContentFragmentM17297x0.m16027o1();
                    break;
                }
                break;
            case 10:
                if (this.f73077m0 != null && (musicContentFragmentM17297x1 = C13655e1.m17297x0(view2.getContext())) != null) {
                    musicContentFragmentM17297x1.m16028p1();
                    break;
                }
                break;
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
        if (369 == i10) {
            mo28815v0((Integer) obj);
            return true;
        }
        if (306 == i10) {
            mo28812s0((String) obj);
            return true;
        }
        if (307 == i10) {
            mo28813t0((String) obj);
            return true;
        }
        if (267 == i10) {
            mo28811r0((Integer) obj);
            return true;
        }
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
        if (91 == i10) {
            mo28808o0((CollectionItemView) obj);
            return true;
        }
        if (95 != i10) {
            return false;
        }
        mo28810q0((C13655e1) obj);
        return true;
    }

    /* JADX WARN: Failed to calculate best type for var: r0v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v24 ??, new type: com.apple.android.music.player.E0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v24 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v24 ??, new type: com.apple.android.music.player.E0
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
    /* JADX WARN: Failed to calculate best type for var: r0v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v27 ??, new type: com.apple.android.music.player.E0
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r0v27 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v27 ??, new type: com.apple.android.music.player.E0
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
    /* JADX WARN: Failed to calculate best type for var: r14v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v0 ??, new type: com.apple.android.music.model.PlaybackItem
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v0 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v0 ??, new type: com.apple.android.music.model.PlaybackItem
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
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: com.apple.android.music.model.PlaybackItem
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v2 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v2 ??, new type: com.apple.android.music.model.PlaybackItem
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
    /* JADX WARN: Failed to calculate best type for var: r14v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v4 ??, new type: com.apple.android.music.model.PlaybackItem
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r14v4 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r14v4 ??, new type: com.apple.android.music.model.PlaybackItem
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
    /* JADX WARN: Failed to calculate best type for var: r22v12 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v12 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r22v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v8 ??, new type: long
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
    	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.calculateFromBounds(FixTypesVisitor.java:159)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.setBestType(FixTypesVisitor.java:136)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:241)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
    Caused by: java.lang.NullPointerException
     */
    /* JADX WARN: Failed to calculate best type for var: r22v8 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v8 ??, new type: long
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
    /* JADX WARN: Failed to calculate best type for var: r22v9 ??
    jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v9 ??, new type: long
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
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r22v8 ??, new type: long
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
            Method dump skipped, instruction units count: 1419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p829q8.C22303Z9.mo11691l():void");
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: o0 */
    public final void mo28808o0(CollectionItemView collectionItemView) {
        m11695n0(2, collectionItemView);
        this.f73079o0 = collectionItemView;
        synchronized (this) {
            this.f73435F0 |= 4;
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
            this.f73435F0 |= 2;
        }
        notifyPropertyChanged(92);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: q0 */
    public final void mo28810q0(C13655e1 c13655e1) {
        this.f73077m0 = c13655e1;
        synchronized (this) {
            this.f73435F0 |= 256;
        }
        notifyPropertyChanged(95);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: r0 */
    public final void mo28811r0(Integer num) {
        this.f73083s0 = num;
        synchronized (this) {
            this.f73435F0 |= 64;
        }
        notifyPropertyChanged(C13449BR.labelColor);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: s0 */
    public final void mo28812s0(String str) {
        this.f73081q0 = str;
        synchronized (this) {
            this.f73435F0 |= 16;
        }
        notifyPropertyChanged(C13449BR.nrPlayShareParticipants);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: t0 */
    public final void mo28813t0(String str) {
        this.f73082r0 = str;
        synchronized (this) {
            this.f73435F0 |= 32;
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
            this.f73435F0 |= 1;
        }
        notifyPropertyChanged(330);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: v */
    public final boolean mo11696v() {
        synchronized (this) {
            try {
                return this.f73435F0 != 0;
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
            this.f73435F0 |= 8;
        }
        notifyPropertyChanged(C13449BR.secondaryLabelColor);
        m11684b0();
    }

    @Override // p829q8.AbstractC22235V9
    /* JADX INFO: renamed from: w0 */
    public final void mo28816w0(ColorStateList colorStateList) {
        this.f73085u0 = colorStateList;
        synchronized (this) {
            this.f73435F0 |= 128;
        }
        notifyPropertyChanged(C13449BR.transportButtonColorStates);
        m11684b0();
    }

    @Override // androidx.databinding.ViewDataBinding
    /* JADX INFO: renamed from: x */
    public final void mo11697x() {
        synchronized (this) {
            this.f73435F0 = 16384L;
        }
        m11684b0();
    }
}
