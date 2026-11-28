package com.google.protobuf;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.google.protobuf.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C4917v extends C4919x {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C4917v f56468h = new C4917v(0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, b> f56469d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map<String, b> f56470e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map<a, b> f56471f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map<a, b> f56472g;

    /* JADX INFO: renamed from: com.google.protobuf.v$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C4908q.b f56473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f56474b;

        public a(C4908q.b bVar, int i10) {
            this.f56473a = bVar;
            this.f56474b = i10;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f56473a == aVar.f56473a && this.f56474b == aVar.f56474b;
        }

        public final int hashCode() {
            return (this.f56473a.hashCode() * 65535) + this.f56474b;
        }
    }

    /* JADX INFO: renamed from: com.google.protobuf.v$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {
    }

    public C4917v() {
        new HashMap();
        new HashMap();
        this.f56471f = new HashMap();
        new HashMap();
    }

    public final b b(C4908q.b bVar, int i10) {
        return this.f56471f.get(new a(bVar, i10));
    }

    public C4917v(int i10) {
        super(C4919x.f56480c);
        Map map = Collections.EMPTY_MAP;
        this.f56469d = map;
        this.f56470e = map;
        this.f56471f = map;
        this.f56472g = map;
    }
}
