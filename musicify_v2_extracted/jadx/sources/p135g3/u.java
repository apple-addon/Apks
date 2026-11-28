package p135g3;

import X2.s;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements s.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final s f58584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s f58585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s f58586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final s f58587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s f58588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final s f58589f;

    public u() {
        this(null, null, null, null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return l.c(this.f58584a, uVar.f58584a) && l.c(this.f58585b, uVar.f58585b) && l.c(this.f58586c, uVar.f58586c) && l.c(this.f58587d, uVar.f58587d) && l.c(this.f58588e, uVar.f58588e) && l.c(this.f58589f, uVar.f58589f);
    }

    public final int hashCode() {
        return this.f58589f.hashCode() + ((this.f58588e.hashCode() + ((this.f58587d.hashCode() + ((this.f58586c.hashCode() + ((this.f58585b.hashCode() + (this.f58584a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PaddingModifier(left=" + this.f58584a + ", start=" + this.f58585b + ", top=" + this.f58586c + ", right=" + this.f58587d + ", end=" + this.f58588e + ", bottom=" + this.f58589f + ')';
    }

    public u(s sVar, s sVar2, s sVar3, s sVar4, s sVar5, s sVar6) {
        this.f58584a = sVar;
        this.f58585b = sVar2;
        this.f58586c = sVar3;
        this.f58587d = sVar4;
        this.f58588e = sVar5;
        this.f58589f = sVar6;
    }

    public /* synthetic */ u(s sVar, s sVar2, s sVar3, s sVar4, int i10) {
        this(new s(0.0f, 3), (i10 & 2) != 0 ? new s(0.0f, 3) : sVar, (i10 & 4) != 0 ? new s(0.0f, 3) : sVar2, new s(0.0f, 3), (i10 & 16) != 0 ? new s(0.0f, 3) : sVar3, (i10 & 32) != 0 ? new s(0.0f, 3) : sVar4);
    }
}
