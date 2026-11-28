package p312p1;

import C4.f;
import androidx.compose.ui.platform.a;
import kotlin.jvm.internal.l;
import p506z0.C0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class J0 implements r1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a.j f67810a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0 f67811b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0 f67812c = f.h(Boolean.FALSE);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p312p1.r1
    public final long a() {
        if (this.f67811b == null) {
            a.j jVar = this.f67810a;
            this.f67811b = f.h(jVar != null ? Y.a(a.this) : C5679q0.f68010c);
            this.f67810a = null;
        }
        C0 c10 = this.f67811b;
        l.d(c10);
        return ((C5679q0) c10.getValue()).f68011a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p312p1.r1
    public final boolean b() {
        return ((Boolean) this.f67812c.getValue()).booleanValue();
    }
}
