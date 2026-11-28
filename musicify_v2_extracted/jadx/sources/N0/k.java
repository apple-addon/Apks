package N0;

import java.util.ArrayList;
import p042bi.J;
import p042bi.s;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends RuntimeException {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f12654a;

    public k(a aVar) {
        this.f12654a = aVar;
        if (aVar.a()) {
            return;
        }
        ArrayList arrayListI = G.b.i(aVar);
        int size = arrayListI.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size];
        for (int i10 = 0; i10 < size; i10++) {
            stackTraceElementArr[i10] = new StackTraceElement("$$compose", "m$" + ((d) arrayListI.get(i10)).f12645a, "SourceFile", 1);
        }
        setStackTrace(stackTraceElementArr);
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(new StackTraceElement[0]);
        return this;
    }

    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object, java.util.List] */
    @Override // java.lang.Throwable
    public final String getMessage() {
        a aVar = this.f12654a;
        if (!aVar.a()) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb2 = new StringBuilder("Composition stack when thrown:\n");
        int i10 = 0;
        if (aVar.a()) {
            p064ci.b bVarI = Bd.c.i();
            J jF = s.F(aVar.f12643a);
            int iD = jF.d();
            for (int i11 = 0; i11 < iD; i11++) {
                ((d) jF.get(i11)).getClass();
            }
            J jF2 = s.F(Bd.c.d(bVarI));
            int iD2 = jF2.d();
            while (i10 < iD2) {
                String str = (String) jF2.get(i10);
                sb2.append("\tat ");
                sb2.append(str);
                sb2.append('\n');
                i10++;
            }
        } else {
            ArrayList arrayListI = G.b.i(aVar);
            int size = arrayListI.size();
            while (i10 < size) {
                d dVar = (d) arrayListI.get(i10);
                sb2.append("\tat $$compose.m$");
                sb2.append(dVar.f12645a);
                sb2.append("(SourceFile:1)\n");
                i10++;
            }
        }
        String string = sb2.toString();
        kotlin.jvm.internal.l.f(string, "toString(...)");
        return string;
    }
}
