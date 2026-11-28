package androidx.room;

import com.google.android.gms.internal.measurement.C4609h0;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: renamed from: androidx.room.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2982p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f33793a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long[] f33794b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean[] f33795c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f33796d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: androidx.room.p$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        private static final /* synthetic */ p169hi.a $ENTRIES;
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
            $ENTRIES = C4609h0.e(aVarArr);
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

    public C2982p(int i10) {
        this.f33794b = new long[i10];
        this.f33795c = new boolean[i10];
    }

    public final boolean a(int[] iArr) {
        ReentrantLock reentrantLock = this.f33793a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : iArr) {
                long[] jArr = this.f33794b;
                long j10 = jArr[i10];
                jArr[i10] = 1 + j10;
                if (j10 == 0) {
                    z10 = true;
                    this.f33796d = true;
                }
            }
            reentrantLock.unlock();
            return z10;
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final boolean b(int[] tableIds) {
        kotlin.jvm.internal.l.g(tableIds, "tableIds");
        ReentrantLock reentrantLock = this.f33793a;
        reentrantLock.lock();
        try {
            boolean z10 = false;
            for (int i10 : tableIds) {
                long[] jArr = this.f33794b;
                long j10 = jArr[i10];
                jArr[i10] = j10 - 1;
                if (j10 == 1) {
                    z10 = true;
                    this.f33796d = true;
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
