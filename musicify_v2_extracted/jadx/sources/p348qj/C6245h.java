package p348qj;

import Ei.b0;
import Yi.b;
import kotlin.jvm.internal.l;
import p021aj.a;
import p021aj.c;

/* JADX INFO: renamed from: qj.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6245h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f74431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f74432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a f74433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b0 f74434d;

    public C6245h(c nameResolver, b classProto, a metadataVersion, b0 sourceElement) {
        l.g(nameResolver, "nameResolver");
        l.g(classProto, "classProto");
        l.g(metadataVersion, "metadataVersion");
        l.g(sourceElement, "sourceElement");
        this.f74431a = nameResolver;
        this.f74432b = classProto;
        this.f74433c = metadataVersion;
        this.f74434d = sourceElement;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6245h)) {
            return false;
        }
        C6245h c6245h = (C6245h) obj;
        return l.c(this.f74431a, c6245h.f74431a) && l.c(this.f74432b, c6245h.f74432b) && l.c(this.f74433c, c6245h.f74433c) && l.c(this.f74434d, c6245h.f74434d);
    }

    public final int hashCode() {
        return this.f74434d.hashCode() + ((this.f74433c.hashCode() + ((this.f74432b.hashCode() + (this.f74431a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClassData(nameResolver=" + this.f74431a + ", classProto=" + this.f74432b + ", metadataVersion=" + this.f74433c + ", sourceElement=" + this.f74434d + ')';
    }
}
