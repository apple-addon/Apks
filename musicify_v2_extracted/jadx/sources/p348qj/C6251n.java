package p348qj;

import Ei.InterfaceC1078k;
import H.C1151a;
import Wi.p;
import Yi.r;
import java.util.List;
import kotlin.jvm.internal.l;
import p021aj.a;
import p021aj.c;
import p021aj.g;
import p021aj.h;

/* JADX INFO: renamed from: qj.n, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6251n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C6249l f74461a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f74462b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC1078k f74463c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final g f74464d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f74465e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a f74466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p f74467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N f74468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final E f74469i;

    public C6251n(C6249l components, c nameResolver, InterfaceC1078k containingDeclaration, g gVar, h versionRequirementTable, a metadataVersion, p pVar, N n10, List typeParameters) {
        String strF;
        l.g(components, "components");
        l.g(nameResolver, "nameResolver");
        l.g(containingDeclaration, "containingDeclaration");
        l.g(versionRequirementTable, "versionRequirementTable");
        l.g(metadataVersion, "metadataVersion");
        l.g(typeParameters, "typeParameters");
        this.f74461a = components;
        this.f74462b = nameResolver;
        this.f74463c = containingDeclaration;
        this.f74464d = gVar;
        this.f74465e = versionRequirementTable;
        this.f74466f = metadataVersion;
        this.f74467g = pVar;
        this.f74468h = new N(this, n10, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (pVar == null || (strF = C1151a.f(new StringBuilder("Class '"), pVar.b().a().f56897a.f56900a, '\'')) == null) ? "[container not found]" : strF);
        this.f74469i = new E(this);
    }

    public final C6251n a(InterfaceC1078k interfaceC1078k, List<r> typeParameterProtos, c nameResolver, g gVar, h versionRequirementTable, a metadataVersion) {
        l.g(typeParameterProtos, "typeParameterProtos");
        l.g(nameResolver, "nameResolver");
        l.g(versionRequirementTable, "versionRequirementTable");
        l.g(metadataVersion, "metadataVersion");
        int i10 = metadataVersion.f29132b;
        if ((i10 != 1 || metadataVersion.f29133c < 4) && i10 <= 1) {
            versionRequirementTable = this.f74465e;
        }
        return new C6251n(this.f74461a, nameResolver, interfaceC1078k, gVar, versionRequirementTable, metadataVersion, this.f74467g, this.f74468h, typeParameterProtos);
    }
}
