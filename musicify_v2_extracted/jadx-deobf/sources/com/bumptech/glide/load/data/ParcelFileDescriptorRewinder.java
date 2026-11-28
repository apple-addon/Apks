package com.bumptech.glide.load.data;

import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ParcelFileDescriptorRewinder implements InterfaceC16286e<ParcelFileDescriptor> {

    /* JADX INFO: renamed from: a */
    public final InternalRewinder f53841a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class InternalRewinder {

        /* JADX INFO: renamed from: a */
        public final ParcelFileDescriptor f53842a;

        public InternalRewinder(ParcelFileDescriptor parcelFileDescriptor) {
            this.f53842a = parcelFileDescriptor;
        }

        public ParcelFileDescriptor rewind() throws IOException {
            ParcelFileDescriptor parcelFileDescriptor = this.f53842a;
            try {
                Os.lseek(parcelFileDescriptor.getFileDescriptor(), 0L, OsConstants.SEEK_SET);
                return parcelFileDescriptor;
            } catch (ErrnoException e10) {
                throw new IOException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C16281a implements InterfaceC16286e.a<ParcelFileDescriptor> {
        @Override // com.bumptech.glide.load.data.InterfaceC16286e.a
        /* JADX INFO: renamed from: a */
        public final Class<ParcelFileDescriptor> mo8460a() {
            return ParcelFileDescriptor.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC16286e.a
        /* JADX INFO: renamed from: b */
        public final InterfaceC16286e<ParcelFileDescriptor> mo8461b(ParcelFileDescriptor parcelFileDescriptor) {
            return new ParcelFileDescriptorRewinder(parcelFileDescriptor);
        }
    }

    public ParcelFileDescriptorRewinder(ParcelFileDescriptor parcelFileDescriptor) {
        this.f53841a = new InternalRewinder(parcelFileDescriptor);
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16286e
    /* JADX INFO: renamed from: a */
    public final ParcelFileDescriptor mo8458a() throws IOException {
        return this.f53841a.rewind();
    }

    /* JADX INFO: renamed from: c */
    public final ParcelFileDescriptor m20120c() throws IOException {
        return this.f53841a.rewind();
    }

    @Override // com.bumptech.glide.load.data.InterfaceC16286e
    /* JADX INFO: renamed from: b */
    public final void mo8459b() {
    }
}
