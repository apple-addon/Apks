package com.google.android.exoplayer2.metadata.id3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class Id3Frame implements com.google.android.exoplayer2.metadata.Metadata.Entry {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public final java.lang.String f52527id;

    public Id3Frame(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.f52527id = r1
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String toString() {
            r0 = this;
            java.lang.String r0 = r0.f52527id
            return r0
    }
}
