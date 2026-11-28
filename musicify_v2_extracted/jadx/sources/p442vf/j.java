package p442vf;

import android.animation.ObjectAnimator;
import android.provider.Settings;
import p442vf.c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class j<S extends c> extends g {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public k f77712x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public i<ObjectAnimator> f77713y;

    public j() {
        throw null;
    }

    @Override // p442vf.g
    public final boolean d(boolean z10, boolean z11, boolean z12) {
        boolean zD = super.d(z10, z11, z12);
        if (this.f77697c != null) {
            Settings.Global.getFloat(this.f77695a.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        if (!isRunning()) {
            this.f77713y.a();
        }
        if (z10 && z12) {
            this.f77713y.e();
        }
        return zD;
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
        throw new UnsupportedOperationException("Method not decompiled: p442vf.j.draw(android.graphics.Canvas):void");
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return ((q) this.f77712x.f77705a).f77680a;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        this.f77712x.getClass();
        return -1;
    }
}
