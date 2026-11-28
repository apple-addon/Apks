package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class MediaItemAsset implements java.io.Externalizable, android.os.Parcelable {
    public static final android.os.Parcelable.Creator<com.apple.android.music.playback.model.MediaItemAsset> CREATOR = null;
    private java.util.HashMap<java.lang.String, java.lang.String> mExtras;
    private java.lang.String mStreamUrl;


    static {
            com.apple.android.music.playback.model.MediaItemAsset$1 r0 = new com.apple.android.music.playback.model.MediaItemAsset$1
            r0.<init>()
            com.apple.android.music.playback.model.MediaItemAsset.CREATOR = r0
            return
    }

    public MediaItemAsset() {
            r1 = this;
            r1.<init>()
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r1.mExtras = r0
            return
    }

    public MediaItemAsset(android.os.Parcel r1) {
            r0 = this;
            r0.<init>()
            java.lang.String r1 = r1.readString()
            r0.mStreamUrl = r1
            return
    }

    @Override // android.os.Parcelable
    public int describeContents() {
            r0 = this;
            r0 = 0
            return r0
    }

    public java.lang.String getExtra(java.lang.String r1) {
            r0 = this;
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.mExtras
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public java.lang.String getStreamUrl() {
            r0 = this;
            java.lang.String r0 = r0.mStreamUrl
            return r0
    }

    public void putExtra(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.mExtras
            r0.put(r1, r2)
            return
    }

    @Override // java.io.Externalizable
    public void readExternal(java.io.ObjectInput r2) throws java.lang.ClassNotFoundException, java.io.IOException {
            r1 = this;
            java.lang.Object r0 = r2.readObject()
            java.lang.String r0 = (java.lang.String) r0
            r1.mStreamUrl = r0
            java.lang.Object r2 = r2.readObject()
            java.util.HashMap r2 = (java.util.HashMap) r2
            r1.mExtras = r2
            return
    }

    public void setStreamUrl(java.lang.String r1) {
            r0 = this;
            r0.mStreamUrl = r1
            return
    }

    @Override // java.io.Externalizable
    public void writeExternal(java.io.ObjectOutput r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = r1.mStreamUrl
            r2.writeObject(r0)
            java.util.HashMap<java.lang.String, java.lang.String> r1 = r1.mExtras
            r2.writeObject(r1)
            return
    }

    @Override // android.os.Parcelable
    public void writeToParcel(android.os.Parcel r1, int r2) {
            r0 = this;
            java.lang.String r2 = r0.mStreamUrl
            r1.writeString(r2)
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r0.mExtras
            r1.writeMap(r0)
            return
    }
}
