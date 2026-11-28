package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@org.bytedeco.javacpp.annotation.Properties(inherit = {com.apple.mediaservices.amskit.bindings.NativeLibraryConfig.class})
public class HTTPTransactionMetrics extends org.bytedeco.javacpp.Pointer {
    static {
            com.apple.mediaservices.amskit.bindings.Loader.load()
            return
    }

    public HTTPTransactionMetrics() {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocate()
            return
    }

    public HTTPTransactionMetrics(long r2) {
            r1 = this;
            r0 = 0
            r1.<init>(r0)
            r1.allocateArray(r2)
            return
    }

    public HTTPTransactionMetrics(org.bytedeco.javacpp.Pointer r1) {
            r0 = this;
            r0.<init>(r1)
            return
    }

    private native void allocate();

    private native void allocateArray(long r1);

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics cellularDataBearerTechnology(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String cellularDataBearerTechnology();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics compressedResponseMessageSize(org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"})
    @org.bytedeco.javacpp.annotation.Optional
    public native org.bytedeco.javacpp.LongPointer compressedResponseMessageSize();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional connectionEndTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics connectionEndTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics connectionReused(org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool*"})
    @org.bytedeco.javacpp.annotation.Optional
    public native org.bytedeco.javacpp.BoolPointer connectionReused();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional connectionStartTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics connectionStartTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional domainLookupEndTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics domainLookupEndTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional domainLookupStartTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics domainLookupStartTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional fetchStartTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics fetchStartTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics formattedDNSAddresses(com.apple.mediaservices.amskit.bindings.StringVector r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.StringVector formattedDNSAddresses();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics getPointer(long r2) {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r0 = new com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics
            r0.<init>(r1)
            org.bytedeco.javacpp.Pointer r1 = r0.offsetAddress(r2)
            com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r1 = (com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics) r1
            return r1
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer getPointer(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r0 = r0.getPointer(r1)
            return r0
    }

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics isConstrained(org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool*"})
    @org.bytedeco.javacpp.annotation.Optional
    public native org.bytedeco.javacpp.BoolPointer isConstrained();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics isTCPFastOpenEnabled(org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool*"})
    @org.bytedeco.javacpp.annotation.Optional
    public native org.bytedeco.javacpp.BoolPointer isTCPFastOpenEnabled();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics networkProtocolName(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String networkProtocolName();

    @Override // org.bytedeco.javacpp.Pointer
    public com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics position(long r1) {
            r0 = this;
            org.bytedeco.javacpp.Pointer r0 = super.position(r1)
            com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r0 = (com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics) r0
            return r0
    }

    @Override // org.bytedeco.javacpp.Pointer
    public /* bridge */ /* synthetic */ org.bytedeco.javacpp.Pointer position(long r1) {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics r0 = r0.position(r1)
            return r0
    }

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics redirectCount(org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"})
    @org.bytedeco.javacpp.annotation.Optional
    public native org.bytedeco.javacpp.LongPointer redirectCount();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional requestEndTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics requestEndTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics requestMessageSize(org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"})
    @org.bytedeco.javacpp.annotation.Optional
    public native org.bytedeco.javacpp.LongPointer requestMessageSize();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional requestStartTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics requestStartTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics resolvedIPAddress(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public native java.lang.String resolvedIPAddress();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional responseEndTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics responseEndTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics responseLoadedFromCache(org.bytedeco.javacpp.BoolPointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool*"})
    @org.bytedeco.javacpp.annotation.Optional
    public native org.bytedeco.javacpp.BoolPointer responseLoadedFromCache();

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional responseStartTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics responseStartTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional secureConnectionEndTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics secureConnectionEndTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public native com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional secureConnectionStartTime();

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics secureConnectionStartTime(com.apple.mediaservices.amskit.bindings.Chrono.TimePoint.Optional r1);

    public native com.apple.mediaservices.amskit.bindings.HTTPTransactionMetrics uncompressedResponseMessageSize(org.bytedeco.javacpp.LongPointer r1);

    @org.bytedeco.javacpp.annotation.Cast({"std::uint64_t*"})
    @org.bytedeco.javacpp.annotation.Optional
    public native org.bytedeco.javacpp.LongPointer uncompressedResponseMessageSize();
}
