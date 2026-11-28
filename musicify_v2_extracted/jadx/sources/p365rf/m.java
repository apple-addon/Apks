package p365rf;

import android.view.View;
import p468x2.C6757a;
import p488y2.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class m extends C6757a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f75091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f75092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l.c f75093f;

    public m(l.c cVar, int i10, boolean z10) {
        this.f75093f = cVar;
        this.f75091d = i10;
        this.f75092e = z10;
    }

    @Override // p468x2.C6757a
    public final void d(View view, j jVar) {
        this.f82839a.onInitializeAccessibilityNodeInfo(view, jVar.f84798a);
        int i10 = this.f75091d;
        int i11 = 0;
        int i12 = i10;
        while (true) {
            l.c cVar = this.f75093f;
            if (i11 >= i10) {
                cVar.getClass();
                jVar.j(j.e.a(i12, 1, 1, 1, this.f75092e, view.isSelected()));
                return;
            } else {
                l lVar = l.this;
                if (lVar.f75072e.f(i11) == 2 || lVar.f75072e.f(i11) == 3) {
                    i12--;
                }
                i11++;
            }
        }
    }
}
