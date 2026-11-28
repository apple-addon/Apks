package p298o8;

import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class i<T> implements b<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f67095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ReentrantReadWriteLock f67096b = new ReentrantReadWriteLock();

    public i(e eVar) {
        this.f67095a = eVar;
    }

    @Override // p298o8.b
    public final List<h<T>> a(String str) {
        ReentrantReadWriteLock.ReadLock lock = this.f67096b.readLock();
        lock.lock();
        try {
            return this.f67095a.a(str);
        } finally {
            lock.unlock();
        }
    }

    @Override // p298o8.b
    public final List<T> b() {
        ReentrantReadWriteLock.ReadLock lock = this.f67096b.readLock();
        lock.lock();
        try {
            return this.f67095a.b();
        } finally {
            lock.unlock();
        }
    }

    @Override // p298o8.b
    public final boolean c() {
        ReentrantReadWriteLock.ReadLock lock = this.f67096b.readLock();
        lock.lock();
        try {
            return this.f67095a.c();
        } finally {
            lock.unlock();
        }
    }

    @Override // p298o8.b
    public final T d(int i10) {
        ReentrantReadWriteLock.ReadLock lock = this.f67096b.readLock();
        lock.lock();
        try {
            return (T) this.f67095a.d(i10);
        } finally {
            lock.unlock();
        }
    }

    @Override // p298o8.b
    public final void e(h<T> hVar) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f67096b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i10 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i11 = 0; i11 < readHoldCount; i11++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f67095a.e(hVar);
            Unit unit = Unit.f62964a;
            while (i10 < readHoldCount) {
                lock.lock();
                i10++;
            }
        } finally {
            while (i10 < readHoldCount) {
                lock.lock();
                i10++;
            }
            writeLock.unlock();
        }
    }

    @Override // p298o8.b
    public final String f(String str) {
        ReentrantReadWriteLock.ReadLock lock = this.f67096b.readLock();
        lock.lock();
        try {
            return (String) this.f67095a.f67076b.get(str);
        } finally {
            lock.unlock();
        }
    }

    @Override // p298o8.b
    public final boolean g() {
        ReentrantReadWriteLock.ReadLock lock = this.f67096b.readLock();
        lock.lock();
        try {
            return this.f67095a.g();
        } finally {
            lock.unlock();
        }
    }

    @Override // p298o8.b
    public final Map<String, String> getMetadata() {
        ReentrantReadWriteLock.ReadLock lock = this.f67096b.readLock();
        lock.lock();
        try {
            return this.f67095a.getMetadata();
        } finally {
            lock.unlock();
        }
    }

    @Override // p298o8.b
    public final void h() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f67096b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i10 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i11 = 0; i11 < readHoldCount; i11++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f67095a.h();
            Unit unit = Unit.f62964a;
            while (i10 < readHoldCount) {
                lock.lock();
                i10++;
            }
        } finally {
            while (i10 < readHoldCount) {
                lock.lock();
                i10++;
            }
            writeLock.unlock();
        }
    }

    @Override // p298o8.b
    public final void i() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f67096b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i10 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i11 = 0; i11 < readHoldCount; i11++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f67095a.i();
            Unit unit = Unit.f62964a;
            while (i10 < readHoldCount) {
                lock.lock();
                i10++;
            }
        } finally {
            while (i10 < readHoldCount) {
                lock.lock();
                i10++;
            }
            writeLock.unlock();
        }
    }

    @Override // p298o8.b
    public final int size() {
        ReentrantReadWriteLock.ReadLock lock = this.f67096b.readLock();
        lock.lock();
        try {
            return this.f67095a.size();
        } finally {
            lock.unlock();
        }
    }
}
