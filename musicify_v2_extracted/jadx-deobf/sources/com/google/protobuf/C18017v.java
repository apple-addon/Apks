package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C18017v extends C18021x {

    /* JADX INFO: renamed from: h */
    public static final C18017v f57965h = new C18017v(0);

    /* JADX INFO: renamed from: d */
    public final Map<String, b> f57966d;

    /* JADX INFO: renamed from: e */
    public final Map<String, b> f57967e;

    /* JADX INFO: renamed from: f */
    public final Map<a, b> f57968f;

    /* JADX INFO: renamed from: g */
    public final Map<a, b> f57969g;

    /* JADX INFO: renamed from: com.google.protobuf.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C18007q.b f57970a;

        /* JADX INFO: renamed from: b */
        public final int f57971b;

        public a(C18007q.b bVar, int i10) {
            this.f57970a = bVar;
            this.f57971b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f57970a == aVar.f57970a && this.f57971b == aVar.f57971b;
        }

        public final int hashCode() {
            return (this.f57970a.hashCode() * 65535) + this.f57971b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    public C18017v() {
        new HashMap();
        new HashMap();
        this.f57968f = new HashMap();
        new HashMap();
    }

    /* JADX INFO: renamed from: b */
    public final b m23990b(C18007q.b bVar, int i10) {
        return this.f57968f.get(new a(bVar, i10));
    }

    public C18017v(int i10) {
        super(C18021x.f57977c);
        Map map = Collections.EMPTY_MAP;
        this.f57966d = map;
        this.f57967e = map;
        this.f57968f = map;
        this.f57969g = map;
    }
}
