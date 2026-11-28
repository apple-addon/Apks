package p413Tf;

/* JADX INFO: renamed from: Tf.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public enum EnumC6470l implements InterfaceC6468j<Object> {
    ALWAYS_TRUE { // from class: Tf.l.a
        @Override // p413Tf.InterfaceC6468j
        public final boolean apply(Object obj) {
            return true;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "Predicates.alwaysTrue()";
        }
    },
    ALWAYS_FALSE { // from class: Tf.l.b
        @Override // p413Tf.InterfaceC6468j
        public final boolean apply(Object obj) {
            return false;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "Predicates.alwaysFalse()";
        }
    },
    IS_NULL { // from class: Tf.l.c
        @Override // p413Tf.InterfaceC6468j
        public final boolean apply(Object obj) {
            return obj == null;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "Predicates.isNull()";
        }
    },
    NOT_NULL { // from class: Tf.l.d
        @Override // p413Tf.InterfaceC6468j
        public final boolean apply(Object obj) {
            return obj != null;
        }

        @Override // java.lang.Enum
        public final String toString() {
            return "Predicates.notNull()";
        }
    };

    EnumC6470l() {
        throw null;
    }
}
