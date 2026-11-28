package com.google.android.exoplayer2.source.hls;

import java.util.Iterator;
import java.util.LinkedList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class HlsSampleAESKeyManager {
    private int currentKeyHashCode = 0;
    private LinkedList<HlsSampleAESKey> sampleAESKeys = new LinkedList<>();

    /* JADX INFO: compiled from: MusicApp */
    public static class HlsSampleAESKey {
        public final byte[] aesSampleKey;
        public final int encryptionMethodType;
        public final boolean persistentKey;
        public final int sourceId;

        public HlsSampleAESKey(int i10, byte[] bArr, int i11, boolean z10) {
            this.sourceId = i10;
            this.aesSampleKey = bArr;
            this.encryptionMethodType = i11;
            this.persistentKey = z10;
        }
    }

    public void addSampleKey(int i10, byte[] bArr, int i11, boolean z10) {
        this.sampleAESKeys.add(new HlsSampleAESKey(i10, bArr, i11, z10));
        if (bArr != null) {
            bArr.hashCode();
        }
        this.sampleAESKeys.size();
    }

    public void clear() {
        this.sampleAESKeys.clear();
    }

    public HlsSampleAESKey getSampleKey(int i10) {
        HlsSampleAESKey next;
        int i11;
        Iterator<HlsSampleAESKey> it = this.sampleAESKeys.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (next.sourceId != i10);
        byte[] bArr = next.aesSampleKey;
        if (bArr != null && ((i11 = this.currentKeyHashCode) == 0 || i11 != bArr.hashCode())) {
            next.aesSampleKey.hashCode();
            this.currentKeyHashCode = next.aesSampleKey.hashCode();
        }
        return next;
    }

    public boolean isEmpty() {
        return this.sampleAESKeys.isEmpty();
    }

    public HlsSampleAESKey peekLastSampleKey() {
        return this.sampleAESKeys.peekLast();
    }

    public void removeSampleKey(int i10) {
        Iterator<HlsSampleAESKey> it = this.sampleAESKeys.iterator();
        while (it.hasNext()) {
            HlsSampleAESKey next = it.next();
            if (next.sourceId == i10) {
                next.aesSampleKey.hashCode();
                it.remove();
                return;
            }
        }
    }
}
