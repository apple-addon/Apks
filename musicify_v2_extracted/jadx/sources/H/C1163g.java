package H;

/* JADX INFO: renamed from: H.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1163g extends kotlin.jvm.internal.n implements p308oi.p<EnumC1176m0, EnumC1176m0, Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O0 f5798a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1163g(O0 o10) {
        super(2);
        this.f5798a = o10;
    }

    @Override // p308oi.p
    public final Boolean invoke(EnumC1176m0 enumC1176m0, EnumC1176m0 enumC1176m1) {
        EnumC1176m0 enumC1176m2 = enumC1176m0;
        EnumC1176m0 enumC1176m3 = enumC1176m1;
        EnumC1176m0 enumC1176m4 = EnumC1176m0.PostExit;
        return Boolean.valueOf(enumC1176m2 == enumC1176m4 && enumC1176m3 == enumC1176m4 && !this.f5798a.a().f5796e);
    }
}
