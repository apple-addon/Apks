package p838qj;

import kotlin.jvm.internal.C19981l;
import p106Ei.InterfaceC1133b0;
import p515Yi.C7997b;
import p552aj.AbstractC8550a;
import p552aj.InterfaceC8552c;

/* JADX INFO: renamed from: qj.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22852h {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8552c f76145a;

    /* JADX INFO: renamed from: b */
    public final C7997b f76146b;

    /* JADX INFO: renamed from: c */
    public final AbstractC8550a f76147c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC1133b0 f76148d;

    public C22852h(InterfaceC8552c nameResolver, C7997b classProto, AbstractC8550a metadataVersion, InterfaceC1133b0 sourceElement) {
        C19981l.m26525g(nameResolver, "nameResolver");
        C19981l.m26525g(classProto, "classProto");
        C19981l.m26525g(metadataVersion, "metadataVersion");
        C19981l.m26525g(sourceElement, "sourceElement");
        this.f76145a = nameResolver;
        this.f76146b = classProto;
        this.f76147c = metadataVersion;
        this.f76148d = sourceElement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22852h)) {
            return false;
        }
        C22852h c22852h = (C22852h) obj;
        return C19981l.m26521c(this.f76145a, c22852h.f76145a) && C19981l.m26521c(this.f76146b, c22852h.f76146b) && C19981l.m26521c(this.f76147c, c22852h.f76147c) && C19981l.m26521c(this.f76148d, c22852h.f76148d);
    }

    public final int hashCode() {
        return this.f76148d.hashCode() + ((this.f76147c.hashCode() + ((this.f76146b.hashCode() + (this.f76145a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.f76145a + ", classProto=" + this.f76146b + ", metadataVersion=" + this.f76147c + ", sourceElement=" + this.f76148d + ')';
    }
}
