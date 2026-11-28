package p453w7;

import F7.z;
import p506z0.Q;

/* JADX INFO: renamed from: w7.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6586x implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f80568a;

    public C6586x(z zVar) {
        this.f80568a = zVar;
    }

    @Override // p506z0.Q
    public final void dispose() {
        z zVar = this.f80568a;
        if (zVar != null) {
            zVar.invoke();
        }
    }
}
