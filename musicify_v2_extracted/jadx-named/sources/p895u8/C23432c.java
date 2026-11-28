package p895u8;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: u8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23432c implements InterfaceC23431b {

    /* JADX INFO: renamed from: a */
    public final LinkedHashMap f78249a = new LinkedHashMap();

    @Override // p895u8.InterfaceC23431b
    /* JADX INFO: renamed from: a */
    public final C23430a mo29722a(C23430a.a type) {
        C23430a c23430a;
        C19981l.m26525g(type, "type");
        synchronized (this) {
            c23430a = (C23430a) this.f78249a.get(type);
        }
        return c23430a;
    }
}
