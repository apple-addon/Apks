package p520Z2;

import p195J3.C2533x;
import p480X2.InterfaceC7615r;

/* JADX INFO: renamed from: Z2.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8124i implements InterfaceC7615r {

    /* JADX INFO: renamed from: a */
    public final int f28162a;

    public C8124i(int i10) {
        this.f28162a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C8124i) && this.f28162a == ((C8124i) obj).f28162a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f28162a);
    }

    public final String toString() {
        return C2533x.m4043d(new StringBuilder("AppWidgetId(appWidgetId="), this.f28162a, ')');
    }
}
