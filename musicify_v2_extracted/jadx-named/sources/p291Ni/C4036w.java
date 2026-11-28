package p291Ni;

import ai.C8533j;
import dj.C18164c;
import kotlin.jvm.internal.C19980k;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21233l;
import tj.C23360c;

/* JADX INFO: renamed from: Ni.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4036w {

    /* JADX INFO: renamed from: d */
    public static final C4036w f13719d;

    /* JADX INFO: renamed from: a */
    public final C4039z f13720a;

    /* JADX INFO: renamed from: b */
    public final a f13721b;

    /* JADX INFO: renamed from: c */
    public final boolean f13722c;

    /* JADX INFO: renamed from: Ni.w$a */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C19980k implements InterfaceC21233l<C18164c, EnumC4007F> {

        /* JADX INFO: renamed from: a */
        public static final a f13723a = new a(1, C4034u.class, "getDefaultReportLevelForAnnotation", "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;", 1);

        @Override // p803oi.InterfaceC21233l
        public final EnumC4007F invoke(C18164c c18164c) {
            C18164c p8 = c18164c;
            C19981l.m26525g(p8, "p0");
            C18164c c18164c2 = C4034u.f13711a;
            InterfaceC4005D.f13657a.getClass();
            C4006E configuredReportLevels = InterfaceC4005D.a.f13659b;
            C8533j c8533j = new C8533j(1, 7, 20);
            C19981l.m26525g(configuredReportLevels, "configuredReportLevels");
            EnumC4007F enumC4007F = (EnumC4007F) ((C23360c.j) configuredReportLevels.f13661c).invoke(p8);
            if (enumC4007F != null) {
                return enumC4007F;
            }
            C4006E c4006e = C4034u.f13713c;
            c4006e.getClass();
            C4035v c4035v = (C4035v) ((C23360c.j) c4006e.f13661c).invoke(p8);
            if (c4035v == null) {
                return EnumC4007F.IGNORE;
            }
            C8533j c8533j2 = c4035v.f13717b;
            return (c8533j2 == null || c8533j2.f29523d - c8533j.f29523d > 0) ? c4035v.f13716a : c4035v.f13718c;
        }
    }

    static {
        C18164c c18164c = C4034u.f13711a;
        C8533j configuredKotlinVersion = C8533j.f29519e;
        C19981l.m26525g(configuredKotlinVersion, "configuredKotlinVersion");
        C4035v c4035v = C4034u.f13714d;
        C8533j c8533j = c4035v.f13717b;
        EnumC4007F globalReportLevel = (c8533j == null || c8533j.f29523d - configuredKotlinVersion.f29523d > 0) ? c4035v.f13716a : c4035v.f13718c;
        C19981l.m26525g(globalReportLevel, "globalReportLevel");
        f13719d = new C4036w(new C4039z(globalReportLevel, globalReportLevel == EnumC4007F.WARN ? null : globalReportLevel), a.f13723a);
    }

    public C4036w(C4039z c4039z, a getReportLevelForAnnotation) {
        C19981l.m26525g(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f13720a = c4039z;
        this.f13721b = getReportLevelForAnnotation;
        this.f13722c = c4039z.f13730d || getReportLevelForAnnotation.invoke(C4034u.f13711a) == EnumC4007F.IGNORE;
    }

    public final String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f13720a + ", getReportLevelForAnnotation=" + this.f13721b + ')';
    }
}
