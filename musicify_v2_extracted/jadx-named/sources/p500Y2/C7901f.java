package p500Y2;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Y2.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7901f extends AbstractC7898c {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f26964a;

    public C7901f(LinkedHashMap linkedHashMap) {
        this.f26964a = linkedHashMap;
    }

    @Override // p500Y2.AbstractC7898c
    /* JADX INFO: renamed from: a */
    public final Map<AbstractC7898c.a<? extends Object>, Object> mo10367a() {
        return Collections.unmodifiableMap(this.f26964a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C7901f) {
            return C19981l.m26521c(this.f26964a, ((C7901f) obj).f26964a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f26964a.hashCode();
    }

    public final String toString() {
        return this.f26964a.toString();
    }

    public C7901f() {
        this(new LinkedHashMap());
    }
}
