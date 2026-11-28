package p916vf;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.Property;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.apple.android.music.R;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.util.ArrayList;
import java.util.Iterator;
import p035Bd.C0354c;

/* JADX INFO: renamed from: vf.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23761p extends AbstractC23754i<ObjectAnimator> {

    /* JADX INFO: renamed from: k */
    public static final int[] f79490k = {533, 567, 850, 750};

    /* JADX INFO: renamed from: l */
    public static final int[] f79491l = {1267, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE, C13449BR.pointerCenterX, 0};

    /* JADX INFO: renamed from: m */
    public static final a f79492m = new a(Float.class, "animationFraction");

    /* JADX INFO: renamed from: c */
    public ObjectAnimator f79493c;

    /* JADX INFO: renamed from: d */
    public ObjectAnimator f79494d;

    /* JADX INFO: renamed from: e */
    public final Interpolator[] f79495e;

    /* JADX INFO: renamed from: f */
    public final C23762q f79496f;

    /* JADX INFO: renamed from: g */
    public int f79497g;

    /* JADX INFO: renamed from: h */
    public boolean f79498h;

    /* JADX INFO: renamed from: i */
    public float f79499i;

    /* JADX INFO: renamed from: j */
    public AbstractC23747b.c f79500j;

    /* JADX INFO: renamed from: vf.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public class a extends Property<C23761p, Float> {
        @Override // android.util.Property
        public final Float get(C23761p c23761p) {
            return Float.valueOf(c23761p.f79499i);
        }

        @Override // android.util.Property
        public final void set(C23761p c23761p, Float f10) {
            ArrayList arrayList;
            C23761p c23761p2 = c23761p;
            float fFloatValue = f10.floatValue();
            c23761p2.f79499i = fFloatValue;
            int i10 = (int) (fFloatValue * 1800.0f);
            int i11 = 0;
            while (true) {
                arrayList = c23761p2.f79472b;
                if (i11 >= arrayList.size()) {
                    break;
                }
                AbstractC23753h.a aVar = (AbstractC23753h.a) arrayList.get(i11);
                int[] iArr = C23761p.f79491l;
                int i12 = i11 * 2;
                int i13 = iArr[i12];
                int[] iArr2 = C23761p.f79490k;
                float f11 = (i10 - i13) / iArr2[i12];
                Interpolator[] interpolatorArr = c23761p2.f79495e;
                aVar.f79467a = C0354c.m561e(interpolatorArr[i12].getInterpolation(f11), 0.0f, 1.0f);
                int i14 = i12 + 1;
                aVar.f79468b = C0354c.m561e(interpolatorArr[i14].getInterpolation((i10 - iArr[i14]) / iArr2[i14]), 0.0f, 1.0f);
                i11++;
            }
            if (c23761p2.f79498h) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((AbstractC23753h.a) it.next()).f79469c = c23761p2.f79496f.f79442c[c23761p2.f79497g];
                }
                c23761p2.f79498h = false;
            }
            c23761p2.f79471a.invalidateSelf();
        }
    }

    public C23761p(Context context, C23762q c23762q) {
        super(2);
        this.f79497g = 0;
        this.f79500j = null;
        this.f79496f = c23762q;
        this.f79495e = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: a */
    public final void mo30107a() {
        ObjectAnimator objectAnimator = this.f79493c;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: b */
    public final void mo30108b() {
        m30117g();
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: c */
    public final void mo30109c(AbstractC23747b.c cVar) {
        this.f79500j = cVar;
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: d */
    public final void mo30110d() {
        ObjectAnimator objectAnimator = this.f79494d;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        mo30107a();
        if (this.f79471a.isVisible()) {
            this.f79494d.setFloatValues(this.f79499i, 1.0f);
            this.f79494d.setDuration((long) ((1.0f - this.f79499i) * 1800.0f));
            this.f79494d.start();
        }
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: e */
    public final void mo30111e() {
        ObjectAnimator objectAnimator = this.f79493c;
        a aVar = f79492m;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, aVar, 0.0f, 1.0f);
            this.f79493c = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f79493c.setInterpolator(null);
            this.f79493c.setRepeatCount(-1);
            this.f79493c.addListener(new C23759n(this));
        }
        if (this.f79494d == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, aVar, 1.0f);
            this.f79494d = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f79494d.setInterpolator(null);
            this.f79494d.addListener(new C23760o(this));
        }
        m30117g();
        this.f79493c.start();
    }

    @Override // p916vf.AbstractC23754i
    /* JADX INFO: renamed from: f */
    public final void mo30112f() {
        this.f79500j = null;
    }

    /* JADX INFO: renamed from: g */
    public final void m30117g() {
        this.f79497g = 0;
        Iterator it = this.f79472b.iterator();
        while (it.hasNext()) {
            ((AbstractC23753h.a) it.next()).f79469c = this.f79496f.f79442c[0];
        }
    }
}
