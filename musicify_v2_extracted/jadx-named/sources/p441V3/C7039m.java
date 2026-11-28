package p441V3;

import java.util.Comparator;
import kotlin.jvm.internal.C19981l;
import p457W.InterfaceC7312Y;

/* JADX INFO: renamed from: V3.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C7039m implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f23746a;

    public /* synthetic */ C7039m(int i10) {
        this.f23746a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f23746a) {
            case 0:
                return Float.compare(((C7040n.a) obj).f23757c, ((C7040n.a) obj2).f23757c);
            default:
                return C19981l.m26526h(((InterfaceC7312Y) obj).getIndex(), ((InterfaceC7312Y) obj2).getIndex());
        }
    }
}
