package p916vf;

import android.animation.ObjectAnimator;
import android.provider.Settings;
import p916vf.AbstractC23748c;

/* JADX INFO: renamed from: vf.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23755j<S extends AbstractC23748c> extends AbstractC23752g {

    /* JADX INFO: renamed from: x */
    public C23756k f79473x;

    /* JADX INFO: renamed from: y */
    public AbstractC23754i<ObjectAnimator> f79474y;

    public C23755j() {
        throw null;
    }

    @Override // p916vf.AbstractC23752g
    /* JADX INFO: renamed from: d */
    public final boolean mo30101d(boolean z10, boolean z11, boolean z12) {
        boolean zMo30101d = super.mo30101d(z10, z11, z12);
        if (this.f79458c != null) {
            Settings.Global.getFloat(this.f79456a.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        if (!isRunning()) {
            this.f79474y.mo30107a();
        }
        if (z10 && z12) {
            this.f79474y.mo30111e();
        }
        return zMo30101d;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:38:0x00e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:40:0x0105  */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // android.graphics.drawable.Drawable
    public final void draw(android.graphics.Canvas r14) {
        /*
            Method dump skipped, instruction units count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p916vf.C23755j.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((C23762q) this.f79473x.f79466a).f79440a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.f79473x.getClass();
        return -1;
    }
}
