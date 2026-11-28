package p348qj;

import Ei.InterfaceC1069b;
import Ei.InterfaceC1072e;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f74475a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements r {
        public static /* synthetic */ void c(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "descriptor";
            } else {
                objArr[0] = "unresolvedSuperClasses";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
            if (i10 != 2) {
                objArr[2] = "reportIncompleteHierarchy";
            } else {
                objArr[2] = "reportCannotInferVisibility";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p348qj.r
        public final void a(InterfaceC1069b interfaceC1069b) {
            if (interfaceC1069b != null) {
                return;
            }
            c(2);
            throw null;
        }

        @Override // p348qj.r
        public final void b(InterfaceC1072e interfaceC1072e, ArrayList arrayList) {
            if (interfaceC1072e != null) {
                return;
            }
            c(0);
            throw null;
        }
    }

    void a(InterfaceC1069b interfaceC1069b);

    void b(InterfaceC1072e interfaceC1072e, ArrayList arrayList);
}
