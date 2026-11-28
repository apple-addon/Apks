package p523zi;

import java.lang.reflect.Member;
import java.lang.reflect.Type;
import java.util.List;
import kotlin.jvm.internal.l;
import p042bi.x;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k implements h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f87566a = new k();

    @Override // p523zi.h
    public final /* bridge */ /* synthetic */ Member a() {
        return null;
    }

    @Override // p523zi.h
    public final List<Type> b() {
        return x.f36258a;
    }

    @Override // p523zi.h
    public final boolean c() {
        return false;
    }

    @Override // p523zi.h
    public final Object call(Object[] args) {
        l.g(args, "args");
        throw new UnsupportedOperationException("call/callBy are not supported for this declaration.");
    }

    @Override // p523zi.h
    public final Type getReturnType() {
        Class TYPE = Void.TYPE;
        l.f(TYPE, "TYPE");
        return TYPE;
    }
}
