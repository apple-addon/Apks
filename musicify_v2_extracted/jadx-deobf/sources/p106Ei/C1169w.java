package p106Ei;

import dj.C18167f;
import kotlin.jvm.internal.C19981l;
import p960xj.InterfaceC25196g;

/* JADX INFO: renamed from: Ei.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1169w<Type extends InterfaceC25196g> extends AbstractC1153l0<Type> {

    /* JADX INFO: renamed from: a */
    public final C18167f f3483a;

    /* JADX INFO: renamed from: b */
    public final Type f3484b;

    public C1169w(C18167f underlyingPropertyName, Type underlyingType) {
        C19981l.m26525g(underlyingPropertyName, "underlyingPropertyName");
        C19981l.m26525g(underlyingType, "underlyingType");
        this.f3483a = underlyingPropertyName;
        this.f3484b = underlyingType;
    }

    @Override // p106Ei.AbstractC1153l0
    /* JADX INFO: renamed from: a */
    public final boolean mo1821a(C18167f c18167f) {
        return C19981l.m26521c(this.f3483a, c18167f);
    }

    public final String toString() {
        return "InlineClassRepresentation(underlyingPropertyName=" + this.f3483a + ", underlyingType=" + this.f3484b + ')';
    }
}
