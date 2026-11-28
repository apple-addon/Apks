package p291Ni;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Map;
import p084Di.C0895r;
import tj.C23360c;

/* JADX INFO: renamed from: Ni.E */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4006E implements InterfaceC4005D {

    /* JADX INFO: renamed from: b */
    public final Object f13660b;

    /* JADX INFO: renamed from: c */
    public final Object f13661c;

    public C4006E() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        this.f13660b = byteArrayOutputStream;
        this.f13661c = new DataOutputStream(byteArrayOutputStream);
    }

    public C4006E(Map map) {
        this.f13660b = map;
        this.f13661c = new C23360c("Java nullability annotation states").m29659f(new C0895r(this, 1));
    }
}
