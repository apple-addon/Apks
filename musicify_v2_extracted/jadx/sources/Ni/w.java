package Ni;

import kotlin.jvm.internal.C5267k;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class w {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f13545d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f13546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f13547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13548c;

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class a extends C5267k implements p308oi.l<p087dj.c, F> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f13549a = new a(1, u.class, "getDefaultReportLevelForAnnotation", "getDefaultReportLevelForAnnotation(Lorg/jetbrains/kotlin/name/FqName;)Lorg/jetbrains/kotlin/load/java/ReportLevel;", 1);

        @Override // p308oi.l
        public final F invoke(p087dj.c cVar) {
            p087dj.c p8 = cVar;
            kotlin.jvm.internal.l.g(p8, "p0");
            p087dj.c cVar2 = u.f13537a;
            D.f13485a.getClass();
            E configuredReportLevels = D.a.f13487b;
            p020ai.j jVar = new p020ai.j(1, 7, 20);
            kotlin.jvm.internal.l.g(configuredReportLevels, "configuredReportLevels");
            F f10 = (F) ((tj.c.j) configuredReportLevels.f13489c).invoke(p8);
            if (f10 != null) {
                return f10;
            }
            E e10 = u.f13539c;
            e10.getClass();
            v vVar = (v) ((tj.c.j) e10.f13489c).invoke(p8);
            if (vVar == null) {
                return F.IGNORE;
            }
            p020ai.j jVar2 = vVar.f13543b;
            return (jVar2 == null || jVar2.f29109d - jVar.f29109d > 0) ? vVar.f13542a : vVar.f13544c;
        }
    }

    static {
        p087dj.c cVar = u.f13537a;
        p020ai.j configuredKotlinVersion = p020ai.j.f29105e;
        kotlin.jvm.internal.l.g(configuredKotlinVersion, "configuredKotlinVersion");
        v vVar = u.f13540d;
        p020ai.j jVar = vVar.f13543b;
        F globalReportLevel = (jVar == null || jVar.f29109d - configuredKotlinVersion.f29109d > 0) ? vVar.f13542a : vVar.f13544c;
        kotlin.jvm.internal.l.g(globalReportLevel, "globalReportLevel");
        f13545d = new w(new z(globalReportLevel, globalReportLevel == F.WARN ? null : globalReportLevel), a.f13549a);
    }

    public w(z zVar, a getReportLevelForAnnotation) {
        kotlin.jvm.internal.l.g(getReportLevelForAnnotation, "getReportLevelForAnnotation");
        this.f13546a = zVar;
        this.f13547b = getReportLevelForAnnotation;
        this.f13548c = zVar.f13556d || getReportLevelForAnnotation.invoke(u.f13537a) == F.IGNORE;
    }

    public final String toString() {
        return "JavaTypeEnhancementState(jsr305=" + this.f13546a + ", getReportLevelForAnnotation=" + this.f13547b + ')';
    }
}
