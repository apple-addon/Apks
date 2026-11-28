package p903uj;

import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;

/* JADX INFO: renamed from: uj.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23555P extends AbstractC23566a0 {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ArrayList f78770c;

    public C23555P(ArrayList arrayList) {
        this.f78770c = arrayList;
    }

    @Override // p903uj.AbstractC23566a0
    /* JADX INFO: renamed from: g */
    public final InterfaceC23572d0 mo29884g(InterfaceC23563Y key) {
        C19981l.m26525g(key, "key");
        if (!this.f78770c.contains(key)) {
            return null;
        }
        InterfaceC1144h interfaceC1144hMo1235d = key.mo1235d();
        C19981l.m26523e(interfaceC1144hMo1235d, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.TypeParameterDescriptor");
        return C23590m0.m29952j((InterfaceC1143g0) interfaceC1144hMo1235d);
    }
}
