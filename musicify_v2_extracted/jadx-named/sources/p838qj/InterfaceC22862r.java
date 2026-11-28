package p838qj;

import java.util.ArrayList;
import p106Ei.InterfaceC1132b;
import p106Ei.InterfaceC1138e;

/* JADX INFO: renamed from: qj.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC22862r {

    /* JADX INFO: renamed from: a */
    public static final a f76191a = new a();

    /* JADX INFO: renamed from: qj.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements InterfaceC22862r {
        /* JADX INFO: renamed from: c */
        public static /* synthetic */ void m29169c(int i10) {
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

        @Override // p838qj.InterfaceC22862r
        /* JADX INFO: renamed from: a */
        public final void mo4772a(InterfaceC1132b interfaceC1132b) {
            if (interfaceC1132b != null) {
                return;
            }
            m29169c(2);
            throw null;
        }

        @Override // p838qj.InterfaceC22862r
        /* JADX INFO: renamed from: b */
        public final void mo4773b(InterfaceC1138e interfaceC1138e, ArrayList arrayList) {
            if (interfaceC1138e != null) {
                return;
            }
            m29169c(0);
            throw null;
        }
    }

    /* JADX INFO: renamed from: a */
    void mo4772a(InterfaceC1132b interfaceC1132b);

    /* JADX INFO: renamed from: b */
    void mo4773b(InterfaceC1138e interfaceC1138e, ArrayList arrayList);
}
