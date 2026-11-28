package p793o8;

import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;

/* JADX INFO: renamed from: o8.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21137i<T> implements InterfaceC21130b<T> {

    /* JADX INFO: renamed from: a */
    public final C21133e f68769a;

    /* JADX INFO: renamed from: b */
    public final ReentrantReadWriteLock f68770b = new ReentrantReadWriteLock();

    public C21137i(C21133e c21133e) {
        this.f68769a = c21133e;
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: a */
    public final List<C21136h<T>> mo27836a(String str) {
        ReentrantReadWriteLock.ReadLock lock = this.f68770b.readLock();
        lock.lock();
        try {
            return this.f68769a.mo27836a(str);
        } finally {
            lock.unlock();
        }
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: b */
    public final List<T> mo27837b() {
        ReentrantReadWriteLock.ReadLock lock = this.f68770b.readLock();
        lock.lock();
        try {
            return this.f68769a.mo27837b();
        } finally {
            lock.unlock();
        }
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: c */
    public final boolean mo27838c() {
        ReentrantReadWriteLock.ReadLock lock = this.f68770b.readLock();
        lock.lock();
        try {
            return this.f68769a.mo27838c();
        } finally {
            lock.unlock();
        }
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: d */
    public final T mo27839d(int i10) {
        ReentrantReadWriteLock.ReadLock lock = this.f68770b.readLock();
        lock.lock();
        try {
            return (T) this.f68769a.mo27839d(i10);
        } finally {
            lock.unlock();
        }
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: e */
    public final void mo27840e(C21136h<T> c21136h) {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f68770b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i10 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i11 = 0; i11 < readHoldCount; i11++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f68769a.mo27840e(c21136h);
            Unit unit = Unit.f64582a;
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

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: f */
    public final String mo27841f(String str) {
        ReentrantReadWriteLock.ReadLock lock = this.f68770b.readLock();
        lock.lock();
        try {
            return (String) this.f68769a.f68750b.get(str);
        } finally {
            lock.unlock();
        }
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: g */
    public final boolean mo27842g() {
        ReentrantReadWriteLock.ReadLock lock = this.f68770b.readLock();
        lock.lock();
        try {
            return this.f68769a.mo27842g();
        } finally {
            lock.unlock();
        }
    }

    @Override // p793o8.InterfaceC21130b
    public final Map<String, String> getMetadata() {
        ReentrantReadWriteLock.ReadLock lock = this.f68770b.readLock();
        lock.lock();
        try {
            return this.f68769a.getMetadata();
        } finally {
            lock.unlock();
        }
    }

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: h */
    public final void mo27843h() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f68770b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i10 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i11 = 0; i11 < readHoldCount; i11++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f68769a.mo27843h();
            Unit unit = Unit.f64582a;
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

    @Override // p793o8.InterfaceC21130b
    /* JADX INFO: renamed from: i */
    public final void mo27844i() {
        ReentrantReadWriteLock reentrantReadWriteLock = this.f68770b;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i10 = 0;
        int readHoldCount = reentrantReadWriteLock.getWriteHoldCount() == 0 ? reentrantReadWriteLock.getReadHoldCount() : 0;
        for (int i11 = 0; i11 < readHoldCount; i11++) {
            lock.unlock();
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            this.f68769a.mo27844i();
            Unit unit = Unit.f64582a;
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

    @Override // p793o8.InterfaceC21130b
    public final int size() {
        ReentrantReadWriteLock.ReadLock lock = this.f68770b.readLock();
        lock.lock();
        try {
            return this.f68769a.size();
        } finally {
            lock.unlock();
        }
    }
}
