package androidx.room;

import com.google.android.gms.internal.measurement.C17167h0;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: renamed from: androidx.room.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9497p {

    /* JADX INFO: renamed from: a */
    public final ReentrantLock f34308a = new ReentrantLock();

    /* JADX INFO: renamed from: b */
    public final long[] f34309b;

    /* JADX INFO: renamed from: c */
    public final boolean[] f34310c;

    /* JADX INFO: renamed from: d */
    public boolean f34311d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.room.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ADD;
        public static final a NO_OP;
        public static final a REMOVE;

        static {
            a aVar = new a("NO_OP", 0);
            NO_OP = aVar;
            a aVar2 = new a("ADD", 1);
            ADD = aVar2;
            a aVar3 = new a("REMOVE", 2);
            REMOVE = aVar3;
            a[] aVarArr = {aVar, aVar2, aVar3};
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

    public C9497p(int i10) {
        this.f34309b = new long[i10];
        this.f34310c = new boolean[i10];
    }

    /* JADX INFO: renamed from: a */
    public final boolean m13854a(int[] iArr) {
        ReentrantLock reentrantLock = this.f34308a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : iArr) {
                long[] jArr = this.f34309b;
                long j10 = jArr[i10];
                jArr[i10] = 1 + j10;
                if (j10 == 0) {
                    z10 = true;
                    this.f34311d = true;
                }
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m13855b(int[] tableIds) {
        C19981l.m26525g(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f34308a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.f34309b;
                long j10 = jArr[i10];
                jArr[i10] = j10 - 1;
                if (j10 == 1) {
                    z10 = true;
                    this.f34311d = true;
                }
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
