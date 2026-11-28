package p498yd;

import com.fasterxml.jackson.core.f;
import java.io.IOException;
import p303od.i;
import p303od.w;
import p518zd.U;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends U<Object> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f85208c;

    public c() {
        super(Object.class);
        this.f85208c = "Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)";
    }

    @Override // p303od.l
    public final void f(Object obj, f fVar, w wVar) throws IOException {
        wVar.getClass();
        throw new i(((p478xd.i) wVar).f83813L, this.f85208c, null);
    }
}
