package p274N0;

import bi.C10058J;
import bi.C10080s;
import ci.C10359b;
import java.util.ArrayList;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p129G.C1477b;

/* JADX INFO: renamed from: N0.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3795k extends RuntimeException {

    /* JADX INFO: renamed from: a */
    public final C3785a f12808a;

    public C3795k(C3785a c3785a) {
        this.f12808a = c3785a;
        if (c3785a.m5769a()) {
            return;
        }
        ArrayList arrayListM2535i = C1477b.m2535i(c3785a);
        int size = arrayListM2535i.size();
        StackTraceElement[] stackTraceElementArr = new StackTraceElement[size];
        for (int i10 = 0; i10 < size; i10++) {
            stackTraceElementArr[i10] = new StackTraceElement("$$compose", "m$" + ((C3788d) arrayListM2535i.get(i10)).f12799a, "SourceFile", 1);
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
        C3785a c3785a = this.f12808a;
        if (!c3785a.m5769a()) {
            return "Composition stack when thrown:";
        }
        StringBuilder sb2 = new StringBuilder("Composition stack when thrown:\n");
        int i10 = 0;
        if (c3785a.m5769a()) {
            C10359b c10359bM565i = C0354c.m565i();
            C10058J c10058jM14402F = C10080s.m14402F(c3785a.f12797a);
            int iMo822d = c10058jM14402F.mo822d();
            for (int i11 = 0; i11 < iMo822d; i11++) {
                ((C3788d) c10058jM14402F.get(i11)).getClass();
            }
            C10058J c10058jM14402F2 = C10080s.m14402F(C0354c.m560d(c10359bM565i));
            int iMo822d2 = c10058jM14402F2.mo822d();
            while (i10 < iMo822d2) {
                String str = (String) c10058jM14402F2.get(i10);
                sb2.append("\tat ");
                sb2.append(str);
                sb2.append('\n');
                i10++;
            }
        } else {
            ArrayList arrayListM2535i = C1477b.m2535i(c3785a);
            int size = arrayListM2535i.size();
            while (i10 < size) {
                C3788d c3788d = (C3788d) arrayListM2535i.get(i10);
                sb2.append("\tat $$compose.m$");
                sb2.append(c3788d.f12799a);
                sb2.append("(SourceFile:1)\n");
                i10++;
            }
        }
        String string = sb2.toString();
        C19981l.m26524f(string, "toString(...)");
        return string;
    }
}
