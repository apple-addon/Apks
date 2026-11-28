package p106Ei;

import java.util.Collection;

/* JADX INFO: renamed from: Ei.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC1132b extends InterfaceC1130a, InterfaceC1105A {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: Ei.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ a[] $VALUES;
        public static final a DECLARATION;
        public static final a DELEGATION;
        public static final a FAKE_OVERRIDE;
        public static final a SYNTHESIZED;

        static {
            a aVar = new a("DECLARATION", 0);
            DECLARATION = aVar;
            a aVar2 = new a("FAKE_OVERRIDE", 1);
            FAKE_OVERRIDE = aVar2;
            a aVar3 = new a("DELEGATION", 2);
            DELEGATION = aVar3;
            a aVar4 = new a("SYNTHESIZED", 3);
            SYNTHESIZED = aVar4;
            $VALUES = new a[]{aVar, aVar2, aVar3, aVar4};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* JADX INFO: renamed from: C0 */
    void mo1859C0(Collection<? extends InterfaceC1132b> collection);

    /* JADX INFO: renamed from: E */
    InterfaceC1132b mo1860E(InterfaceC1138e interfaceC1138e, EnumC1106B enumC1106B, AbstractC1160p abstractC1160p, a aVar);

    @Override // p106Ei.InterfaceC1130a, p106Ei.InterfaceC1150k
    /* JADX INFO: renamed from: a */
    InterfaceC1132b mo1846a();

    a getKind();

    @Override // p106Ei.InterfaceC1130a
    /* JADX INFO: renamed from: k */
    Collection<? extends InterfaceC1132b> mo1857k();
}
