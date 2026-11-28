package fj;

import bi.C10087z;
import dj.C18164c;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import kotlin.jvm.internal.C19987r;
import p134G4.C1513I;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: fj.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18505w implements InterfaceC18501s {

    /* JADX INFO: renamed from: Y */
    public static final /* synthetic */ InterfaceC23823l<Object>[] f59754Y;

    /* JADX INFO: renamed from: A */
    public final C18504v f59755A;

    /* JADX INFO: renamed from: B */
    public final C18504v f59756B;

    /* JADX INFO: renamed from: C */
    public final C18504v f59757C;

    /* JADX INFO: renamed from: D */
    public final C18504v f59758D;

    /* JADX INFO: renamed from: E */
    public final C18504v f59759E;

    /* JADX INFO: renamed from: F */
    public final C18504v f59760F;

    /* JADX INFO: renamed from: G */
    public final C18504v f59761G;

    /* JADX INFO: renamed from: H */
    public final C18504v f59762H;

    /* JADX INFO: renamed from: I */
    public final C18504v f59763I;

    /* JADX INFO: renamed from: J */
    public final C18504v f59764J;

    /* JADX INFO: renamed from: K */
    public final C18504v f59765K;

    /* JADX INFO: renamed from: L */
    public final C18504v f59766L;

    /* JADX INFO: renamed from: M */
    public final C18504v f59767M;

    /* JADX INFO: renamed from: N */
    public final C18504v f59768N;

    /* JADX INFO: renamed from: O */
    public final C18504v f59769O;

    /* JADX INFO: renamed from: P */
    public final C18504v f59770P;

    /* JADX INFO: renamed from: Q */
    public final C18504v f59771Q;

    /* JADX INFO: renamed from: R */
    public final C18504v f59772R;

    /* JADX INFO: renamed from: S */
    public final C18504v f59773S;

    /* JADX INFO: renamed from: T */
    public final C18504v f59774T;

    /* JADX INFO: renamed from: U */
    public final C18504v f59775U;

    /* JADX INFO: renamed from: V */
    public final C18504v f59776V;

    /* JADX INFO: renamed from: W */
    public final C18504v f59777W;

    /* JADX INFO: renamed from: X */
    public final C18504v f59778X;

    /* JADX INFO: renamed from: a */
    public boolean f59779a;

    /* JADX INFO: renamed from: b */
    public final C18504v f59780b = new C18504v(InterfaceC18484b.c.f59725a, this);

    /* JADX INFO: renamed from: c */
    public final C18504v f59781c;

    /* JADX INFO: renamed from: d */
    public final C18504v f59782d;

    /* JADX INFO: renamed from: e */
    public final C18504v f59783e;

    /* JADX INFO: renamed from: f */
    public final C18504v f59784f;

    /* JADX INFO: renamed from: g */
    public final C18504v f59785g;

    /* JADX INFO: renamed from: h */
    public final C18504v f59786h;

    /* JADX INFO: renamed from: i */
    public final C18504v f59787i;

    /* JADX INFO: renamed from: j */
    public final C18504v f59788j;

    /* JADX INFO: renamed from: k */
    public final C18504v f59789k;

    /* JADX INFO: renamed from: l */
    public final C18504v f59790l;

    /* JADX INFO: renamed from: m */
    public final C18504v f59791m;

    /* JADX INFO: renamed from: n */
    public final C18504v f59792n;

    /* JADX INFO: renamed from: o */
    public final C18504v f59793o;

    /* JADX INFO: renamed from: p */
    public final C18504v f59794p;

    /* JADX INFO: renamed from: q */
    public final C18504v f59795q;

    /* JADX INFO: renamed from: r */
    public final C18504v f59796r;

    /* JADX INFO: renamed from: s */
    public final C18504v f59797s;

    /* JADX INFO: renamed from: t */
    public final C18504v f59798t;

    /* JADX INFO: renamed from: u */
    public final C18504v f59799u;

    /* JADX INFO: renamed from: v */
    public final C18504v f59800v;

    /* JADX INFO: renamed from: w */
    public final C18504v f59801w;

    /* JADX INFO: renamed from: x */
    public final C18504v f59802x;

    /* JADX INFO: renamed from: y */
    public final C18504v f59803y;

    /* JADX INFO: renamed from: z */
    public final C18504v f59804z;

    static {
        C19987r c19987r = new C19987r(C18505w.class, "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;", 0);
        C19966H c19966h = C19965G.f64588a;
        f59754Y = new InterfaceC23823l[]{c19966h.mo26497e(c19987r), C1513I.m2609c(C18505w.class, "withDefinedIn", "getWithDefinedIn()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "modifiers", "getModifiers()Ljava/util/Set;", 0, c19966h), C1513I.m2609c(C18505w.class, "startFromName", "getStartFromName()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "debugMode", "getDebugMode()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "verbose", "getVerbose()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "unitReturnType", "getUnitReturnType()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "withoutReturnType", "getWithoutReturnType()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "enhancedTypes", "getEnhancedTypes()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "normalizedVisibilities", "getNormalizedVisibilities()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "renderDefaultVisibility", "getRenderDefaultVisibility()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "renderDefaultModality", "getRenderDefaultModality()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "renderConstructorDelegation", "getRenderConstructorDelegation()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "includePropertyConstant", "getIncludePropertyConstant()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;", 0, c19966h), C1513I.m2609c(C18505w.class, "withoutTypeParameters", "getWithoutTypeParameters()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "withoutSuperTypes", "getWithoutSuperTypes()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;", 0, c19966h), C1513I.m2609c(C18505w.class, "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;", 0, c19966h), C1513I.m2609c(C18505w.class, "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;", 0, c19966h), C1513I.m2609c(C18505w.class, "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;", 0, c19966h), C1513I.m2609c(C18505w.class, "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;", 0, c19966h), C1513I.m2609c(C18505w.class, "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;", 0, c19966h), C1513I.m2609c(C18505w.class, "receiverAfterName", "getReceiverAfterName()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "renderCompanionObjectName", "getRenderCompanionObjectName()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;", 0, c19966h), C1513I.m2609c(C18505w.class, "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;", 0, c19966h), C1513I.m2609c(C18505w.class, "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;", 0, c19966h), C1513I.m2609c(C18505w.class, "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;", 0, c19966h), C1513I.m2609c(C18505w.class, "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;", 0, c19966h), C1513I.m2609c(C18505w.class, "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z", 0, c19966h), c19966h.mo26497e(new C19987r(C18505w.class, "renderConstructorKeyword", "getRenderConstructorKeyword()Z", 0)), C1513I.m2609c(C18505w.class, "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "renderTypeExpansions", "getRenderTypeExpansions()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "renderFunctionContracts", "getRenderFunctionContracts()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z", 0, c19966h), C1513I.m2609c(C18505w.class, "informativeErrorType", "getInformativeErrorType()Z", 0, c19966h)};
    }

    public C18505w() {
        Boolean bool = Boolean.TRUE;
        this.f59781c = new C18504v(bool, this);
        this.f59782d = new C18504v(bool, this);
        this.f59783e = new C18504v(EnumC18500r.ALL_EXCEPT_ANNOTATIONS, this);
        Boolean bool2 = Boolean.FALSE;
        this.f59784f = new C18504v(bool2, this);
        this.f59785g = new C18504v(bool2, this);
        this.f59786h = new C18504v(bool2, this);
        this.f59787i = new C18504v(bool2, this);
        this.f59788j = new C18504v(bool2, this);
        this.f59789k = new C18504v(bool, this);
        this.f59790l = new C18504v(bool2, this);
        this.f59791m = new C18504v(bool2, this);
        this.f59792n = new C18504v(bool2, this);
        this.f59793o = new C18504v(bool, this);
        this.f59794p = new C18504v(bool, this);
        this.f59795q = new C18504v(bool2, this);
        this.f59796r = new C18504v(bool2, this);
        this.f59797s = new C18504v(bool2, this);
        this.f59798t = new C18504v(bool2, this);
        this.f59799u = new C18504v(bool2, this);
        this.f59800v = new C18504v(null, this);
        this.f59801w = new C18504v(bool2, this);
        this.f59802x = new C18504v(bool2, this);
        this.f59803y = new C18504v(C18502t.f59751a, this);
        this.f59804z = new C18504v(C18503u.f59752a, this);
        this.f59755A = new C18504v(bool, this);
        this.f59756B = new C18504v(EnumC18508z.RENDER_OPEN, this);
        this.f59757C = new C18504v(AbstractC18496n.b.a.f59741a, this);
        this.f59758D = new C18504v(EnumC18482C.PLAIN, this);
        this.f59759E = new C18504v(EnumC18480A.ALL, this);
        this.f59760F = new C18504v(bool2, this);
        this.f59761G = new C18504v(bool2, this);
        this.f59762H = new C18504v(EnumC18481B.DEBUG, this);
        this.f59763I = new C18504v(bool2, this);
        this.f59764J = new C18504v(bool2, this);
        this.f59765K = new C18504v(C10087z.f36821a, this);
        this.f59766L = new C18504v(C18506x.f59805a, this);
        this.f59767M = new C18504v(null, this);
        this.f59768N = new C18504v(EnumC18483a.NO_ARGUMENTS, this);
        this.f59769O = new C18504v(bool2, this);
        this.f59770P = new C18504v(bool, this);
        this.f59771Q = new C18504v(bool, this);
        this.f59772R = new C18504v(bool2, this);
        this.f59773S = new C18504v(bool2, this);
        this.f59774T = new C18504v(bool, this);
        this.f59775U = new C18504v(bool, this);
        new C18504v(bool2, this);
        this.f59776V = new C18504v(bool2, this);
        this.f59777W = new C18504v(bool2, this);
        this.f59778X = new C18504v(bool, this);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: a */
    public final void mo24667a() {
        InterfaceC23823l<Object> interfaceC23823l = f59754Y[30];
        this.f59760F.m29330d(Boolean.TRUE, interfaceC23823l);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: b */
    public final void mo24669b() {
        InterfaceC23823l<Object> interfaceC23823l = f59754Y[31];
        this.f59761G.m29330d(Boolean.TRUE, interfaceC23823l);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: c */
    public final void mo24671c() {
        InterfaceC23823l<Object> interfaceC23823l = f59754Y[21];
        this.f59801w.m29330d(Boolean.TRUE, interfaceC23823l);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: d */
    public final void mo24673d(EnumC18482C enumC18482C) {
        C19981l.m26525g(enumC18482C, "<set-?>");
        this.f59758D.m29330d(enumC18482C, f59754Y[28]);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: e */
    public final void mo24675e(InterfaceC18484b interfaceC18484b) {
        this.f59780b.m29330d(interfaceC18484b, f59754Y[0]);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: f */
    public final void mo24677f() {
        InterfaceC23823l<Object> interfaceC23823l = f59754Y[4];
        this.f59784f.m29330d(Boolean.TRUE, interfaceC23823l);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: g */
    public final void mo24679g(EnumC18480A enumC18480A) {
        C19981l.m26525g(enumC18480A, "<set-?>");
        this.f59759E.m29330d(enumC18480A, f59754Y[29]);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: h */
    public final Set<C18164c> mo24681h() {
        return (Set) this.f59766L.m29329c(this, f59754Y[36]);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: i */
    public final void mo24683i() {
        InterfaceC23823l<Object> interfaceC23823l = f59754Y[22];
        this.f59802x.m29330d(Boolean.TRUE, interfaceC23823l);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: j */
    public final void mo24685j() {
        InterfaceC23823l<Object> interfaceC23823l = f59754Y[6];
        this.f59786h.m29330d(Boolean.TRUE, interfaceC23823l);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: k */
    public final void mo24687k(Set<? extends EnumC18500r> set) {
        C19981l.m26525g(set, "<set-?>");
        this.f59783e.m29330d(set, f59754Y[3]);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: l */
    public final void mo24688l(LinkedHashSet linkedHashSet) {
        this.f59766L.m29330d(linkedHashSet, f59754Y[36]);
    }

    @Override // fj.InterfaceC18501s
    /* JADX INFO: renamed from: m */
    public final void mo24689m() {
        this.f59781c.m29330d(Boolean.FALSE, f59754Y[1]);
    }

    /* JADX INFO: renamed from: n */
    public final boolean m24703n() {
        return ((Boolean) this.f59786h.m29329c(this, f59754Y[6])).booleanValue();
    }
}
