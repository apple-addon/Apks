package p442vf;

import Bd.c;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class p extends i<ObjectAnimator> {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int[] f77729k = {533, 567, 850, 750};
    public static final int[] l = {1267, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, BR.pointerCenterX, 0};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final a f77730m = new a(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ObjectAnimator f77731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f77732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Interpolator[] f77733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final q f77734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f77735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f77736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f77737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b.c f77738j;

    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<p, Float> {
        @Override // android.util.Property
        public final Float get(p pVar) {
            return Float.valueOf(pVar.f77737i);
        }

        @Override // android.util.Property
        public final void set(p pVar, Float f10) {
            ArrayList arrayList;
            p pVar2 = pVar;
            float fFloatValue = f10.floatValue();
            pVar2.f77737i = fFloatValue;
            int i10 = (int) (fFloatValue * 1800.0f);
            int i11 = 0;
            while (true) {
                arrayList = pVar2.f77711b;
                if (i11 >= arrayList.size()) {
                    break;
                }
                h.a aVar = (h.a) arrayList.get(i11);
                int[] iArr = p.l;
                int i12 = i11 * 2;
                int i13 = iArr[i12];
                int[] iArr2 = p.f77729k;
                float f11 = (i10 - i13) / iArr2[i12];
                Interpolator[] interpolatorArr = pVar2.f77733e;
                aVar.f77706a = c.e(interpolatorArr[i12].getInterpolation(f11), 0.0f, 1.0f);
                int i14 = i12 + 1;
                aVar.f77707b = c.e(interpolatorArr[i14].getInterpolation((i10 - iArr[i14]) / iArr2[i14]), 0.0f, 1.0f);
                i11++;
            }
            if (pVar2.f77736h) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((h.a) it.next()).f77708c = pVar2.f77734f.f77682c[pVar2.f77735g];
                }
                pVar2.f77736h = false;
            }
            pVar2.f77710a.invalidateSelf();
        }
    }

    public p(Context context, q qVar) {
        super(2);
        this.f77735g = 0;
        this.f77738j = null;
        this.f77734f = qVar;
        this.f77733e = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // p442vf.i
    public final void a() {
        ObjectAnimator objectAnimator = this.f77731c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p442vf.i
    public final void b() {
        g();
    }

    @Override // p442vf.i
    public final void c(b.c cVar) {
        this.f77738j = cVar;
    }

    @Override // p442vf.i
    public final void d() {
        ObjectAnimator objectAnimator = this.f77732d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (this.f77710a.isVisible()) {
            this.f77732d.setFloatValues(this.f77737i, 1.0f);
            this.f77732d.setDuration((long) ((1.0f - this.f77737i) * 1800.0f));
            this.f77732d.start();
        }
    }

    @Override // p442vf.i
    public final void e() {
        ObjectAnimator objectAnimator = this.f77731c;
        a aVar = f77730m;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, aVar, 0.0f, 1.0f);
            this.f77731c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f77731c.setInterpolator(null);
            this.f77731c.setRepeatCount(-1);
            this.f77731c.addListener(new n(this));
        }
        if (this.f77732d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, aVar, 1.0f);
            this.f77732d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f77732d.setInterpolator(null);
            this.f77732d.addListener(new o(this));
        }
        g();
        this.f77731c.start();
    }

    @Override // p442vf.i
    public final void f() {
        this.f77738j = null;
    }

    public final void g() {
        this.f77735g = 0;
        Iterator it = this.f77711b.iterator();
        while (it.hasNext()) {
            ((h.a) it.next()).f77708c = this.f77734f.f77682c[0];
        }
    }
}
