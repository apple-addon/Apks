package F5;

import p082de.AbstractC4927f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h<T> extends AbstractC4927f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final T f3896b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f3897c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f3898d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a f3899e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public h(Object value, i verificationMode, a aVar) {
        super(2);
        kotlin.jvm.internal.l.g(value, "value");
        kotlin.jvm.internal.l.g(verificationMode, "verificationMode");
        this.f3896b = value;
        this.f3897c = "e";
        this.f3898d = verificationMode;
        this.f3899e = aVar;
    }

    @Override // p082de.AbstractC4927f
    public final T F0() {
        return this.f3896b;
    }

    @Override // p082de.AbstractC4927f
    public final AbstractC4927f b1(String str, p308oi.l<? super T, Boolean> lVar) {
        T t9 = this.f3896b;
        return lVar.invoke(t9).booleanValue() ? this : new g(t9, this.f3897c, str, this.f3899e, this.f3898d);
    }
}
