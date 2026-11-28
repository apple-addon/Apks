package p226kd;

import com.fasterxml.jackson.core.e;
import com.fasterxml.jackson.core.i;
import com.fasterxml.jackson.core.j;
import java.util.HashSet;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f62828c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public a f62829d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f62830e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f62831f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f62832g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f62833h;

    public c(int i10, c cVar, a aVar) {
        this.f52475a = i10;
        this.f62828c = cVar;
        this.f62829d = aVar;
        this.f52476b = -1;
    }

    @Override // com.fasterxml.jackson.core.j
    public final String a() {
        return this.f62831f;
    }

    public final c c() {
        c cVar = this.f62830e;
        if (cVar == null) {
            a aVar = this.f62829d;
            c cVar2 = new c(2, this, aVar != null ? new a(aVar.f62819a) : null);
            this.f62830e = cVar2;
            return cVar2;
        }
        cVar.f52475a = 2;
        cVar.f52476b = -1;
        cVar.f62831f = null;
        cVar.f62833h = false;
        cVar.f62832g = null;
        a aVar2 = cVar.f62829d;
        if (aVar2 != null) {
            aVar2.f62820b = null;
            aVar2.f62821c = null;
            aVar2.f62822d = null;
        }
        return cVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0022  */
    /* JADX WARN: Code duplicated, block: B:28:0x0055  */
    public final int d(String str) throws i {
        boolean z10;
        if (this.f52475a != 2 || this.f62833h) {
            return 4;
        }
        this.f62833h = true;
        this.f62831f = str;
        a aVar = this.f62829d;
        if (aVar != null) {
            String str2 = aVar.f62820b;
            if (str2 == null) {
                aVar.f62820b = str;
            } else {
                if (str.equals(str2)) {
                    z10 = true;
                } else {
                    String str3 = aVar.f62821c;
                    if (str3 == null) {
                        aVar.f62821c = str;
                    } else if (str.equals(str3)) {
                        z10 = true;
                    } else {
                        if (aVar.f62822d == null) {
                            HashSet<String> hashSet = new HashSet<>(16);
                            aVar.f62822d = hashSet;
                            hashSet.add(aVar.f62820b);
                            aVar.f62822d.add(aVar.f62821c);
                        }
                        z10 = !aVar.f62822d.add(str);
                    }
                }
                if (z10) {
                    throw new e(aVar.f62819a, F9.j.c("Duplicate field '", str, "'"));
                }
            }
            z10 = false;
            if (z10) {
                throw new e(aVar.f62819a, F9.j.c("Duplicate field '", str, "'"));
            }
        }
        return this.f52476b < 0 ? 0 : 1;
    }

    public final int e() {
        int i10 = this.f52475a;
        if (i10 == 2) {
            if (!this.f62833h) {
                return 5;
            }
            this.f62833h = false;
            this.f52476b++;
            return 2;
        }
        if (i10 == 1) {
            int i11 = this.f52476b;
            this.f52476b = i11 + 1;
            if (i11 >= 0) {
                return 1;
            }
        } else {
            int i12 = this.f52476b + 1;
            this.f52476b = i12;
            if (i12 != 0) {
                return 3;
            }
        }
        return 0;
    }
}
