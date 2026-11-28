package com.google.protobuf;

/* JADX INFO: renamed from: com.google.protobuf.O */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C17957O {

    /* JADX INFO: renamed from: a */
    public AbstractC17989h f57275a;

    /* JADX INFO: renamed from: b */
    public C18021x f57276b;

    /* JADX INFO: renamed from: c */
    public volatile InterfaceC17988g0 f57277c;

    /* JADX INFO: renamed from: d */
    public volatile AbstractC17989h f57278d;

    static {
        C18021x.m23992a();
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC17988g0 m23333a(InterfaceC17988g0 interfaceC17988g0) {
        if (this.f57277c == null) {
            synchronized (this) {
                if (this.f57277c == null) {
                    try {
                        if (this.f57275a != null) {
                            this.f57277c = interfaceC17988g0.getParserForType().parseFrom(this.f57275a, this.f57276b);
                            this.f57278d = this.f57275a;
                        } else {
                            this.f57277c = interfaceC17988g0;
                            this.f57278d = AbstractC17989h.f57332b;
                        }
                    } catch (C17951L unused) {
                        this.f57277c = interfaceC17988g0;
                        this.f57278d = AbstractC17989h.f57332b;
                    }
                }
            }
        }
        return this.f57277c;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC17989h m23334b() {
        if (this.f57278d != null) {
            return this.f57278d;
        }
        AbstractC17989h abstractC17989h = this.f57275a;
        if (abstractC17989h != null) {
            return abstractC17989h;
        }
        synchronized (this) {
            try {
                if (this.f57278d != null) {
                    return this.f57278d;
                }
                if (this.f57277c == null) {
                    this.f57278d = AbstractC17989h.f57332b;
                } else {
                    this.f57278d = this.f57277c.toByteString();
                }
                return this.f57278d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C17957O)) {
            return false;
        }
        C17957O c17957o = (C17957O) obj;
        InterfaceC17988g0 interfaceC17988g0 = this.f57277c;
        InterfaceC17988g0 interfaceC17988g1 = c17957o.f57277c;
        if (interfaceC17988g0 == null && interfaceC17988g1 == null) {
            return m23334b().equals(c17957o.m23334b());
        }
        if (interfaceC17988g0 == null || interfaceC17988g1 == null) {
            return interfaceC17988g0 != null ? interfaceC17988g0.equals(c17957o.m23333a(interfaceC17988g0.getDefaultInstanceForType())) : m23333a(interfaceC17988g1.getDefaultInstanceForType()).equals(interfaceC17988g1);
        }
        return interfaceC17988g0.equals(interfaceC17988g1);
    }

    public int hashCode() {
        return 1;
    }
}
