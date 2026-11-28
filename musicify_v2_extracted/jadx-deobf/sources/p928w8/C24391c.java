package p928w8;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: w8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class C24391c {

    /* JADX INFO: renamed from: a */
    public final a f82408a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: w8.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a CANCEL;
        public static final a CANCELALL;
        public static final a ENQUEUE;
        public static final a PAUSE;
        public static final a RESUME;
        public static final a START;
        public static final a STOP;

        static {
            a aVar = new a("ENQUEUE", 0);
            ENQUEUE = aVar;
            a aVar2 = new a("PAUSE", 1);
            PAUSE = aVar2;
            a aVar3 = new a("RESUME", 2);
            RESUME = aVar3;
            a aVar4 = new a("STOP", 3);
            STOP = aVar4;
            a aVar5 = new a("START", 4);
            START = aVar5;
            a aVar6 = new a("CANCEL", 5);
            CANCEL = aVar6;
            a aVar7 = new a("CANCELALL", 6);
            CANCELALL = aVar7;
            a[] aVarArr = {aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
            $VALUES = aVarArr;
            $ENTRIES = C17167h0.m21477e(aVarArr);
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

    public C24391c(a type) {
        C19981l.m26525g(type, "type");
        this.f82408a = type;
    }
}
